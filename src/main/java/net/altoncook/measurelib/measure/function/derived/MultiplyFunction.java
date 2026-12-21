package net.altoncook.measurelib.measure.function.derived;

// TODO: allow unit conversion. Ex. 500 m / 10 s = 50 m / s
public class MultiplyFunction extends BasicMathFunction {
    protected MultiplyFunction() {
        super("multiply");
    }

    @Override
    double applyFunction(double magnitude1, double magnitude2) {
        return magnitude1 * magnitude2;
    }
}