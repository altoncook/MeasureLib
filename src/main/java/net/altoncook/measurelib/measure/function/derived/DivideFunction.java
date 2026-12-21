package net.altoncook.measurelib.measure.function.derived;

public class DivideFunction extends BasicMathFunction {
    protected DivideFunction() {
        super("divide");
    }

    @Override
    double applyFunction(double magnitude1, double magnitude2) {
        return magnitude1 / magnitude2;
    }
}
