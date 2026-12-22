package net.altoncook.measurelib.measure.function;

import net.altoncook.measurelib.measure.Measure;
import net.altoncook.measurelib.measure.constant.Constant;
import net.altoncook.measurelib.unit.foundation.Unit;

public abstract class SimpleUnaryMathFunction extends MathFunction {
    public SimpleUnaryMathFunction(String name) {
        super(name);
    }

    public Measure<?> applyUnary(Measure<?> measure) {

        // if any measures are null return null
        if (measure == null) {
            return null;
        }

        double outputMagnitude = applyFunction(measure.getUnit().toBaseDelta(measure.get()));


        return createMeasure(outputMagnitude, measure.getUnit());
    }

    @SuppressWarnings("unchecked")
    private <U extends Unit<U>> Measure<U> createMeasure(double magnitude, Unit<? extends Unit<?>> unit) {
        return new Measure<>(magnitude, (U) unit);
    }

    @SuppressWarnings("unchecked")
    private <U extends Unit<U>> Measure<U> createMeasure(double magnitude, Unit<? extends Unit<?>> unit, Constant constant) {
        return new Measure<>(magnitude, (U) unit, constant);
    }

    abstract double applyFunction(double magnitude);
}
