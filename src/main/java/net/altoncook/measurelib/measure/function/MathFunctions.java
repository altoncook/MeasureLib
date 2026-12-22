package net.altoncook.measurelib.measure.function;

public class MathFunctions {
    public static final MathFunction ADD = new SimpleBinaryMathFunction("add") {
        @Override
        double applyFunction(double magnitude1, double magnitude2) {
            return magnitude1 + magnitude2;
        }
    };

    public static final MathFunction SUBTRACT = new SimpleBinaryMathFunction("subtract") {
        @Override
        double applyFunction(double magnitude1, double magnitude2) {
            return magnitude1 - magnitude2;
        }
    };

    public static final MathFunction MULTIPLY = new SimpleBinaryMathFunction("multiply") {
        @Override
        double applyFunction(double magnitude1, double magnitude2) {
            return magnitude1 * magnitude2;
        }
    };

    public static final MathFunction DIVIDE = new SimpleBinaryMathFunction("divide") {
        @Override
        double applyFunction(double magnitude1, double magnitude2) {
            return magnitude1 / magnitude2;
        }
    };
}
