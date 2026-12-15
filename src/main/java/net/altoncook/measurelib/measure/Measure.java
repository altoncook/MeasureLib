package net.altoncook.measurelib.measure;

import net.altoncook.measurelib.measure.constant.Constant;
import net.altoncook.measurelib.measure.notation.ScientificNotation;
import net.altoncook.measurelib.unit.foundation.Unit;
import net.altoncook.measurelib.unit.derived.dimensions.si.DistanceUnit;
import net.altoncook.measurelib.unit.derived.dimensions.si.MassUnit;

/**
 * Represents a {@link Unit} and the amount of it as a magnitude.
 *
 * @param <U> Dimension of the unit e.g. {@link DistanceUnit}, {@link MassUnit}.
 */
public class Measure<U extends Unit<U>> {
    // TODO: Combine Complex Measure and Measure into one by making a class that hold can hold a complex value and a real one???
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
        double normalized = (this.constant != null)
                ? this.constant.normalize(this.magnitude)
                : this.magnitude;

        double correctedMagnitude = (constant != null)
                ? constant.convert(normalized)
                : normalized;

        return new Measure<>(correctedMagnitude, this.unit, constant);
    }

    /**
     * Gets the magnitude of the Measure. Note this does not convert it to the base unit.
     *
     * @return Magnitude of the Measure in terms of its unit.
     */
    public double get() {
        return this.magnitude;
    }

    public U getUnit() {
        return this.unit;
    }

    public Constant getConstant() {
        return this.constant;
    }

    @Override
    public String toString() {
        return sci(3);
    }

    public String sci(int sigFigs) {
        return ScientificNotation.format(this, sigFigs);
    }

    public String sci(int sigFigs, boolean useSymbols) {
        return ScientificNotation.format(this, sigFigs, useSymbols);
    }

    public String sci(boolean useSymbols) {
        return ScientificNotation.format(this, 3, useSymbols);
    }
}