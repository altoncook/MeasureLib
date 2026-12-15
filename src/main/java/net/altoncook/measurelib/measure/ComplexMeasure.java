// TODO: Truly implement

 package net.altoncook.measurelib.measure;


import net.altoncook.measurelib.unit.foundation.Unit;

public class ComplexMeasure<U extends Unit<U>> {

}
/*
import net.altoncook.measurelib.unit.foundation.Unit;
import net.altoncook.measurelib.unit.derived.dimensions.si.DistanceUnit;
import net.altoncook.measurelib.unit.derived.dimensions.si.MassUnit;

/**
 * Represents a {@link Unit} and the amount of it as a complex magnitude.
 *
 * @param <U> Dimension of the unit e.g. {@link DistanceUnit}, {@link MassUnit}.
 *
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
        // TODO: Rework to include the ScientificNotation class
        String realStr = new Measure<>(realMagnitude, unit).sci(sigFigs).replace(" " + unit.name, "");
        String imaginaryStr = new Measure<>(Math.abs(imaginaryMagnitude), unit).sci(sigFigs).replace(" " + unit.name, "");
        String sign = imaginaryMagnitude < 0 ? "-" : "+";

        return "(%s %s %si) %s".formatted(realStr, sign, imaginaryStr, unit.name);
    }
}
*/