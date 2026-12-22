package net.altoncook.measurelib.unit.foundation.compound;

import net.altoncook.measurelib.unit.foundation.Unit;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class CompoundUnit extends Unit<CompoundUnit> {

    // TODO: Rewrite this class and split it up
    private static final Map<Map<Unit<?>, Double>, CompoundUnit> CACHE = new ConcurrentHashMap<>();

    private final Map<Unit<?>, Double> units; // All units and corresponding powers included for this unit

    private CompoundUnit(Map<? extends Unit<?>, Double> units) {
        super(buildName(units, true), buildName(units, false), buildSymbol(units), null, calculateScaleFactor(units));
        this.units = Collections.unmodifiableMap(new LinkedHashMap<>(units));
    }

    public static CompoundUnit from(Map<? extends Unit<?>, Double> rawUnits) {
        Map<Unit<?>, Double> normalized = flatten(rawUnits);
        return CACHE.computeIfAbsent(normalized, CompoundUnit::new);
    }

    private static Map<Unit<?>, Double> flatten(Map<? extends Unit<?>, Double> rawUnits) {
        Map<Unit<?>, Double> result = new LinkedHashMap<>();
        for (var entry : rawUnits.entrySet()) {

            Unit<?> unit = entry.getKey();
            Double rawExp = entry.getValue();
            if (unit == null || rawExp == null) { // Skip null entries
                continue;
            }
            double exp = rawExp;
            if (Math.abs(exp) <= 1e-12 || !Double.isFinite(exp)) { // S
                // skip infinite or near-0 powers of units
                continue;
            }

            if (unit instanceof CompoundUnit compoundUnit) { // if the unit is a compound unit, flatten it out
                compoundUnit.units.forEach(
                        (innerUnit, innerExp) ->
                                result.merge(innerUnit, innerExp * exp, Double::sum)
                );
            } else { // add units and exponent to result and combine duplicate entries into one
                result.merge(unit, exp, Double::sum);
            }
        }
        // remove any terms that canceled out to 0 when added
        result.entrySet().removeIf(e -> Math.abs(e.getValue()) <= 1e-12);

        return result;
    }

    private static String formatPart(Unit<?> unit, double exp, boolean usePlural) {
        String label = usePlural ? unit.name : unit.nameSingle;
        if (exp == 1.0) return label;
        String expStr = (exp == Math.rint(exp)) ? String.valueOf((long) exp) : String.valueOf(exp);
        return label + "^" + expStr;
    }

    private static String formatSymbolPart(Unit<?> unit, double exp) {
        if (exp == 1.0) return unit.symbol;
        String expStr = (exp == Math.rint(exp)) ? String.valueOf((long) exp) : String.valueOf(exp);
        return unit.symbol + "^" + expStr;
    }

    private static String buildSymbol(Map<? extends Unit<?>, Double> units) {
        if (units.isEmpty()) return "1";

        String num = units.entrySet().stream()
                .filter(e -> e.getValue() > 0)
                .map(e -> formatSymbolPart(e.getKey(), e.getValue()))
                .collect(Collectors.joining("·"));

        String den = units.entrySet().stream()
                .filter(e -> e.getValue() < 0)
                .map(e -> formatSymbolPart(e.getKey(), -e.getValue()))
                .collect(Collectors.joining("·"));

        if (den.isEmpty()) return num;
        if (num.isEmpty()) return "1 / " + den;
        return num + " / " + den;
    }

    private static String buildName(Map<? extends Unit<?>, Double> units, boolean pluralNumerator) {
        if (units.isEmpty()) return "";

        String num = units.entrySet().stream()
                .filter(e -> e.getValue() > 0)
                .map(e -> formatPart(e.getKey(), e.getValue(), pluralNumerator))
                .collect(Collectors.joining(" "));

        String den = units.entrySet().stream()
                .filter(e -> e.getValue() < 0)
                .map(e -> formatPart(e.getKey(), -e.getValue(), false)) // Denominator is always singular!
                .collect(Collectors.joining(" "));

        if (den.isEmpty()) return num;
        if (num.isEmpty()) return "per " + den;
        return num + " per " + den;
    }

    private static double calculateScaleFactor(Map<? extends Unit<?>, Double> units) {
        double scale = 1.0;
        for (var entry : units.entrySet()) {
            scale *= Math.pow(entry.getKey().toBaseDelta(1.0), entry.getValue());
        }
        return scale;
    }

    @Override
    public CompoundUnit times(Unit<?> other) {
        Objects.requireNonNull(other, "Unit cannot be null");
        Map<Unit<?>, Double> next = new LinkedHashMap<>(this.units);
        next.merge(other, 1.0, Double::sum);
        return CompoundUnit.from(next);
    }

    @Override
    public CompoundUnit per(Unit<?> other) {
        Objects.requireNonNull(other, "Unit cannot be null");
        Map<Unit<?>, Double> next = new LinkedHashMap<>(this.units);
        next.merge(other, -1.0, Double::sum);
        return CompoundUnit.from(next);
    }

    @Override
    public CompoundUnit pow(double power) {
        Map<Unit<?>, Double> next = new LinkedHashMap<>();
        this.units.forEach((u, exp) -> next.put(u, exp * power));
        return CompoundUnit.from(next);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof CompoundUnit that)) return false;
        return Objects.equals(units, that.units);
    }

    @Override
    public int hashCode() {
        return Objects.hash(units);
    }
}
