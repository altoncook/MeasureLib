package net.altoncook.measurelib.measure.function.foundation;

import net.altoncook.measurelib.measure.Measure;

public abstract class MathFunction {
    public String name;

    public MathFunction(String name) {
        this.name = name;

    }

    public abstract Measure<?> apply(Measure<?> measure1, Measure<?> measure2);
}
