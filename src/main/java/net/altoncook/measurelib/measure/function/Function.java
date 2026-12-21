package net.altoncook.measurelib.measure.function;

import net.altoncook.measurelib.measure.Measure;
import net.altoncook.measurelib.measure.constant.PhysicalConstants;

public abstract class Function {
    public String name;

    public Function(String name) {
        this.name = name;

    }

    public abstract Measure<?> apply(Measure<?>... measures);
}
