package net.altoncook.measurelib.measure.function.derived;

public class AddFunction extends BasicMathFunction {
    protected AddFunction() {
        super("add");
    }

    @Override
    double applyFunction(double magnitude1, double magnitude2) {
        return magnitude1 + magnitude2;
    }
}
