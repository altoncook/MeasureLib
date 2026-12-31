package net.altoncook.measurelib.measure;

import net.altoncook.measurelib.measure.constant.Constant;
import net.altoncook.measurelib.measure.notation.DecimalNotation;
import net.altoncook.measurelib.measure.notation.ScientificNotation;
import net.altoncook.measurelib.unit.derived.dimension.si.DistanceUnit;
import net.altoncook.measurelib.unit.derived.dimension.si.MassUnit;
import net.altoncook.measurelib.unit.foundation.Unit;

/**
 * Represents a {@link Unit} and the amount of it as a magnitude.
 *
 * @param <U> Dimension of the unit e.g. {@link DistanceUnit}, {@link MassUnit}.
 */
public class Measure<U extends Unit<U>> {
    // TODO: change magnitudes from doubles to BigDecimal
    private final double magnitude;
    private final U unit;
    private final Constant constant;

    public Measure(double magnitude, U unit) {
        this.magnitude = magnitude;
        this.unit = unit;
        this.constant = null;
    }

    public Measure(double magnitude, U unit, Constant constant) {
        this.magnitude = magnitude;
        this.unit = unit;
        this.constant = constant;
    }

    public Measure<U> in(U other) {
        // if the other unit is the same as this unit, just return this
        if (other == this.unit) {
            return this;
        }
        return new Measure<>(other.fromBaseUnit(this.unit.toBaseUnit(this.magnitude)), other);
    }

    public Measure<U> inTerms(Constant constant) {
        double normalized = this.get();

        double correctedMagnitude = (constant != null)
                ? constant.convert(normalized)
                : normalized;

        return new Measure<>(correctedMagnitude, this.unit, constant);
    }

    /**
     * Adds two measures. This works by converting both into the base, and then adding. If the inputs share a measure, It then converts it back. When adding units with offsets like degrees Celsius, it may produce weird outcomes due to counting the offset twice. Please see {@link #plusDelta}.
     * @param other Other measure to add with this one.
     * @return Output measure.
     */
    public Measure<U> plus(Measure<U> other) {
        if (other == null) return null;

        // always preform calculations in the base to make it more standardized
        Measure<U> output = createMeasure(this.getUnit().toBaseUnit(this.get()) + other.getUnit().toBaseUnit(other.get()), getUnit().getBaseUnit());

        // if the measures share the unit, output it in the original, not the base.
        if (this.getUnit() == other.getUnit()) {
            output = output.in(this.getUnit());
        }

        return output;
    }

    /**
     * Subtracts two measures. This works by converting both into the base, and then subtracting. If the inputs share a measure, It then converts it back. When subtracting units with offsets like degrees Celsius, it may produce weird outcomes due to counting the offset twice. Please see {@link #minusDelta}.
     * @param other Other measure to subtract with this one.
     * @return Output measure.
     */
    public Measure<U> minus(Measure<U> other) {
        if (other == null) return null;

        Measure<U> output = createMeasure(this.getUnit().toBaseUnit(this.get()) - other.getUnit().toBaseUnit(other.get()), getUnit().getBaseUnit());

        if (this.getUnit() == other.getUnit()) {
            output = output.in(this.getUnit());
        }

        return output;
    }

    public Measure<U> plusDelta(Measure<U> other) {
        if (other == null) return null;

        Measure<U> output = createMeasure(this.getUnit().toBaseUnit(this.get()) + other.getUnit().toBaseDelta(other.get()), getUnit().getBaseUnit());

        if (this.getUnit() == other.getUnit()) {
            output = output.in(this.getUnit());
        }

        return output;
    }

    public Measure<U> minusDelta(Measure<U> other) {
        if (other == null) return null;

        Measure<U> output = createMeasure(this.getUnit().toBaseUnit(this.get()) - other.getUnit().toBaseDelta(other.get()), getUnit().getBaseUnit());

        if (this.getUnit() == other.getUnit()) {
            output = output.in(this.getUnit());
        }

        return output;
    }

    public Measure<U> times(double scalar) {
        return new Measure<>(this.getRaw() * scalar, this.getUnit(), this.getConstant());
    }

    public Measure<U> dividedBy(double scalar) {
        return new Measure<>(this.getRaw() / scalar, this.getUnit(), this.getConstant());
    }

    public Measure<?> times(Measure<?> other) {
        if (other == null) return null;

        return this.<U>createMeasure(this.get() * other.get(), this.getUnit().times(other.getUnit()));
    }

    public Measure<?> dividedBy(Measure<?> other) {
        if (other == null) return null;

        return this.<U>createMeasure(this.get() / other.get(), this.getUnit().per(other.getUnit()));
    }

    @SuppressWarnings("unchecked")
    private <T extends Unit<T>> Measure<T> createMeasure(double magnitude, Unit<? extends Unit<?>> unit) {
        return new Measure<>(magnitude, (T) unit);
    }

    /**
     * Gets the magnitude of the measure. Note this does not convert it to the base unit but does normalize it out of its constant.
     *
     * @return Magnitude of the measure in terms of its unit.
     */
    public double get() {
        return this.constant != null ? this.constant.normalize(this.magnitude) : this.magnitude;
    }

    /**
     * Gets the magnitude of the measure. Note this does not convert it to the base unit and does not normalize it out of its constant.
     *
     * @return Magnitude of the measure in terms of its unit and constant.
     */
    public double getRaw() {
        return this.magnitude;
    }

    /**
     * Gets the unit of the measure.
     * @return The unit.
     */
    public U getUnit() {
        return this.unit;
    }

    public Constant getConstant() {
        return this.constant;
    }

    public String decimal(int sigFigs, boolean useSymbols) {
        return DecimalNotation.format(this, sigFigs, useSymbols);
    }

    public String decimal(int sigFigs) {
        return decimal(sigFigs, true);
    }

    public String decimal(boolean useSymbols) {
        return decimal(3, useSymbols);
    }

    public String decimal() {
        return decimal(3);
    }

    public String sci(int sigFigs, boolean useSymbols) {
        return ScientificNotation.format(this, sigFigs, useSymbols);
    }

    public String sci(int sigFigs) {
        return sci(sigFigs, true);
    }

    public String sci(boolean useSymbols) {
        return sci(3, useSymbols);
    }

    public String sci() {
        return sci(3);
    }

    @Override
    public String toString() {
        if (Math.abs(this.magnitude) > 10000 || Math.abs(this.magnitude) < 0.0001) {
            return sci();
        }
        return decimal();
    }

}