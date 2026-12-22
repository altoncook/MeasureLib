package net.altoncook.measurelib.measure.function;

public class SubtractFunction extends BasicMathFunction {
    protected SubtractFunction() {
        super("subtract");
    }

    @Override
    double applyFunction(double magnitude1, double magnitude2) {
        return magnitude1 - magnitude2;
    }
}
