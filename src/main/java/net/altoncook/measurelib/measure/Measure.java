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
     * Gets the Unit of the measure.
     * @return The unit.
     */
    public U getUnit() {
        return this.unit;
    }

    public Constant getConstant() {
        return this.constant;
    }

    @Override
    public String toString() {
        if (Math.abs(this.magnitude) > 10000 || Math.abs(this.magnitude) < 0.0001) {
            return sci();
        }
        return decimal();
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
}