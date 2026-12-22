package net.altoncook.measurelib.measure.function;

import net.altoncook.measurelib.measure.Measure;

public abstract class MathFunction {
    public String name;

    public MathFunction(String name) {
        this.name = name;

    }

    /**
     * Applies the function to 2 measures and outputs another measure. Ordering of the values does matter, for example when dividing or subtracting.
     * @param measure1 First measure.
     * @param measure2 Second measure;
     * @return Output measure.
     */
    public abstract Measure<?> apply(Measure<?> measure1, Measure<?> measure2);
}
