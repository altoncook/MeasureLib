package net.altoncook.measurelib.measure;

import net.altoncook.measurelib.unit.Unit;

/**
 * Represents a {@link Unit} and the amount of it as a complex magnitude.
 *
 * @param <U> Dimension of the unit e.g. {@link net.altoncook.measurelib.unit.dimensions.DistanceUnit}, {@link net.altoncook.measurelib.unit.dimensions.MassUnit}.
 */
public class ComplexMeasure<U extends Unit<U>> {
    private final double realMagnitude;
    private final double imaginaryMagnitude;
    private final U unit;

    public ComplexMeasure(double realMagnitude, double imaginaryMagnitude, U unit) {
        this.realMagnitude = realMagnitude;
        this.imaginaryMagnitude = imaginaryMagnitude;
        this.unit = unit;
    }

    @Override
    public String toString() {
        return sci(3);
    }

    public String sci(int sigFigs) {
        String realStr = new Measure<>(realMagnitude, unit).sci(sigFigs).replace(" " + unit.name, "");
        String imaginaryStr = new Measure<>(Math.abs(imaginaryMagnitude), unit).sci(sigFigs).replace(" " + unit.name, "");
        String sign = imaginaryMagnitude < 0 ? "-" : "+";

        return "(%s %s %si) %s".formatted(realStr, sign, imaginaryStr, unit.name);
    }
}
