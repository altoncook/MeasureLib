package net.altoncook.measurelib.measure.function;

import net.altoncook.measurelib.measure.Measure;

public abstract class MathFunction {
    public String name;

    public MathFunction(String name) {
        this.name = name;

    }

    /**
     * Applies the function to some number of measures and outputs another measure. Ordering of the values does matter, for example when dividing or subtracting.
     * @param measures Measures.
     * @return Output measure.
     */
    public abstract Measure<?> apply(Measure<?>... measures);
}
