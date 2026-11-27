package net.altoncook.measurelib.unit;

import net.altoncook.measurelib.measure.Measure;
import net.altoncook.measurelib.unit.compound.CompoundUnit;

import java.util.Map;
import java.util.Objects;

public abstract class Unit {
    public final String name; // Human-readable name of the unit. should be plural,ve.g. meters
    public final String nameSingle; // Human-readable name of the unit singular, e.g. meter
    public final String symbol; // Symbol of the unit. e.g. m, mm, s, K

    private final Unit baseUnit; // Base unit this unit is connected to. will be null if this is a base unit

    private final UnitConverter converter; // Converts to and from the base unit

    public Unit(String name, String nameSingle, String symbol, Unit baseUnit, UnitConverter converter) {
        this.name = name;
        this.nameSingle = nameSingle;
        this.symbol = symbol;
        this.baseUnit = baseUnit;
        this.converter = converter;
    }

    protected Unit(String name, String nameSingle, String symbol, Unit baseUnit, double scaleFactor) {
        this.name = name;
        this.nameSingle = nameSingle;
        this.symbol = symbol;
        this.baseUnit = baseUnit;
        this.converter = UnitConverter.linear(scaleFactor);
    }

    public Unit getBaseUnit() {
        return this.baseUnit;
    }

    abstract public Measure<?> of(double magnitude);

    public CompoundUnit times(Unit other) {
        Objects.requireNonNull(other, "Unit cannot be null");
        return CompoundUnit.from(Map.of(this, 1.0)).times(other);
    }

    public CompoundUnit per(Unit other) {
        Objects.requireNonNull(other, "Unit cannot be null");
        return CompoundUnit.from(Map.of(this, 1.0)).per(other);
    }

    public CompoundUnit pow(double power) {
        return CompoundUnit.from(Map.of(this, 1.0)).pow(power);
    }

    public CompoundUnit squared() {
        return pow(2);
    }

    public CompoundUnit cubed() {
        return pow(3);
    }

    public double toBaseUnit(double nativeMagnitude) {
        return this.converter.toBase().apply(nativeMagnitude);
    }

    public double fromBaseUnit(double baseMagnitude) {
        return this.converter.fromBase().apply(baseMagnitude);
    }

    public double toBaseDelta(double nativeDelta) {
        return converter.toBaseDelta().apply(nativeDelta);
    }

    public double fromBaseDelta(double baseDelta) {
        return converter.fromBaseDelta().apply(baseDelta);
    }

    @Override
    public String toString() {
        return "%s, %s (%s)".formatted(this.nameSingle, this.name, this.symbol);
    }
}
