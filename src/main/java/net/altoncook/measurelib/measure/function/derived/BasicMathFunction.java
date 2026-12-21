package net.altoncook.measurelib.measure.function.derived;

import net.altoncook.measurelib.measure.Measure;
import net.altoncook.measurelib.measure.function.foundation.MathFunction;
import net.altoncook.measurelib.unit.foundation.Unit;

public abstract class BasicMathFunction extends MathFunction {
    public BasicMathFunction(String name) {
        super(name);
    }

    @Override
    public Measure<?> apply(Measure<?> measure1, Measure<?> measure2) {

        // if any measures are null return null
        if (measure1 == null || measure2 == null) {
            return null;
        }

        // get the base unit for the first term
        Unit<? extends Unit<?>> baseUnit = measure1.getUnit().getBaseUnit();


        // check to see if the measures being added together share a base unit with each other
        if (baseUnit != measure2.getUnit().getBaseUnit()) {
            System.err.println("Error adding, measures are not compatible: " + measure1 + ", " + measure2);
            return null;
        }

        double combinedMagnitude = applyFunction(measure1.getUnit().toBaseDelta(measure1.get()), measure2.getUnit().toBaseDelta(measure2.get()));


        return createMeasure(combinedMagnitude, baseUnit);
    }

    @SuppressWarnings("unchecked")
    private <U extends Unit<U>> Measure<U> createMeasure(double magnitude, Unit<? extends Unit<?>> unit) {
        return new Measure<>(magnitude, (U) unit);
    }

    abstract double applyFunction(double magnitude1, double magnitude2);
}
