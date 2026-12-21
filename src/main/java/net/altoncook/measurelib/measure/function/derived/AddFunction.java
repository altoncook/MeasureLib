package net.altoncook.measurelib.measure.function.derived;

import net.altoncook.measurelib.measure.Measure;
import net.altoncook.measurelib.measure.function.Function;
import net.altoncook.measurelib.unit.foundation.Unit;

import java.util.Arrays;

public class AddFunction extends Function {
    public AddFunction() {
        super("add");
    }

    @Override
    public Measure<?> apply(Measure<?>... measures) {

        // if measures are null or empty return null
        if (measures == null || measures.length == 1) {
            return null;
        }

        for (Measure<? extends Unit<?>> measure : measures) {
            if (measure == null) return null;
        }

        // get the base unit for the first term
        Unit<? extends Unit<?>> baseUnit = measures[0].getUnit().getBaseUnit();

        double magnitude = 0;

        // check to see if everything being added together share a base unit with the first term
        for (var measure : measures) {
            if (baseUnit != measure.getUnit().getBaseUnit()) {
                System.err.println("Error adding, measures are not compatible: " + Arrays.toString(measures));
                return null;
            }

            magnitude += measure.getUnit().toBaseDelta(measure.get());
        }

        return createMeasure(magnitude, baseUnit);
    }

    @SuppressWarnings("unchecked")
    private <U extends Unit<U>> Measure<U> createMeasure(double magnitude, Unit<? extends Unit<?>> unit) {
        return new Measure<>(magnitude, (U) unit);
    }
}
