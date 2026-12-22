package net.altoncook.measurelib.measure.function;

import net.altoncook.measurelib.measure.Measure;
import net.altoncook.measurelib.measure.constant.Constant;
import net.altoncook.measurelib.unit.foundation.Unit;

import java.util.Arrays;

public abstract class SimpleBinaryMathFunction extends MathFunction {
    public SimpleBinaryMathFunction(String name) {
        super(name);
    }

    @Override
    public final Measure<?> apply(Measure<?>... measures) {
        if (measures == null || measures.length != 2) {
            throw new IllegalArgumentException(this.name + " requires exactly 2 measures");
        }
        return applyBinary(measures[0], measures[1]);
    }

    public Measure<?> applyBinary(Measure<?> measure1, Measure<?> measure2) {
        // if any measures are null return null
        if (measure1 == null || measure2 == null) {
            return null;
        }

        // get the base unit for the first term
        Unit<? extends Unit<?>> baseUnit = measure1.getUnit().getBaseUnit();

        // check to see if the measures being added together share a base unit with each other
        if (baseUnit != measure2.getUnit().getBaseUnit()) {
            throw new ArithmeticException("Measures are not compatible: " + measure1 + ", " + measure2);
        }
        double outputMagnitude;

        if (measure1.getUnit() == measure2.getUnit()) { // if the measures share a unit, keep it

            if (measure1.getConstant() != null && measure1.getConstant() == measure2.getConstant()) { // if the measures share and have a constant, keep it

                outputMagnitude = applyFunction(measure1.getRaw(), measure2.getRaw());
                return createMeasure(outputMagnitude, measure1.getUnit(), measure1.getConstant());
            } else { // else remove constants

                outputMagnitude = applyFunction(measure1.get(), measure2.get());
                return createMeasure(outputMagnitude, measure1.getUnit());
            }
        } else { // else convert to base unit

            if (measure1.getConstant() != null && measure1.getConstant() == measure2.getConstant()) { // if the measures share and have a constant, keep it

                outputMagnitude = applyFunction(measure1.getUnit().toBaseDelta(measure1.getRaw()), measure2.getUnit().toBaseDelta(measure2.getRaw()));
                return createMeasure(outputMagnitude, baseUnit, measure1.getConstant());
            } else { // else remove constants

                outputMagnitude = applyFunction(measure1.getUnit().toBaseDelta(measure1.get()), measure2.getUnit().toBaseDelta(measure2.get()));
                return createMeasure(outputMagnitude, baseUnit);
            }
        }

    }

    @SuppressWarnings("unchecked")
    private <U extends Unit<U>> Measure<U> createMeasure(double magnitude, Unit<? extends Unit<?>> unit) {
        return new Measure<>(magnitude, (U) unit);
    }

    @SuppressWarnings("unchecked")
    private <U extends Unit<U>> Measure<U> createMeasure(double magnitude, Unit<? extends Unit<?>> unit, Constant constant) {
        return new Measure<>(magnitude, (U) unit, constant);
    }

    abstract double applyFunction(double magnitude1, double magnitude2);
}
