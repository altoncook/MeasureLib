package net.altoncook.measurelib.unit.foundation;

import net.altoncook.measurelib.measure.Measure;
import net.altoncook.measurelib.measure.constant.Constant;
import net.altoncook.measurelib.unit.foundation.compound.CompoundUnit;
import net.altoncook.measurelib.unit.foundation.convert.UnitConverter;

import java.util.Map;
import java.util.Objects;

public abstract class Unit<U extends Unit<U>> {
    public final String name; // Human-readable name of the unit. should be plural,ve.g. meters
    public final String nameSingle; // Human-readable name of the unit singular, e.g. meter
    public final String symbol; // Symbol of the unit. e.g. m, mm, s, K

    private final Unit<U> baseUnit; // Base unit this unit is connected to. will be null if this is a base unit

    private final UnitConverter converter; // Converts to and from the base unit

    public Unit(String name, String nameSingle, String symbol, Unit<U> baseUnit, UnitConverter converter) {
        this.name = name;
        this.nameSingle = nameSingle;
        this.symbol = symbol;
        this.baseUnit = baseUnit;
        this.converter = converter;
    }

    protected Unit(String name, String nameSingle, String symbol, Unit<U> baseUnit, double scaleFactor) {
        this.name = name;
        this.nameSingle = nameSingle;
        this.symbol = symbol;
        this.baseUnit = baseUnit;
        this.converter = UnitConverter.linear(scaleFactor);
    }

    public Unit<U> getBaseUnit() {
        return this.baseUnit == null ? this : this.baseUnit;
    }

    @SuppressWarnings("unchecked")
    protected final U self() {
        return (U) this;
    }

    public Measure<U> of(double magnitude) {
        return new Measure<>(magnitude, self());
    }

    public Measure<U> of(double magnitude, Constant constant) {
        return new Measure<>(magnitude, self(), constant);
    }

    public CompoundUnit times(Unit<?> other) {
        Objects.requireNonNull(other, "Unit cannot be null");
        return CompoundUnit.from(Map.of(this, 1.0)).times(other);
    }

    public CompoundUnit per(Unit<?> other) {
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
        return "%s, %s (%s)".formatted(this.name, this.nameSingle, this.symbol);
    }
}
