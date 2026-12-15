package net.altoncook.measurelib.measure.constant;

public final class Constant {
    public final String name;
    public final String symbol;
    public final double measure;

    public Constant(String name, String symbol, double measure) {
        this.name = name;
        this.symbol = symbol;
        this.measure = measure;
    }

    public double get() {
        return this.measure;
    }

    public double normalize(double value) {
        return value * this.measure;
    }

    public double convert(double value) {
        return value / this.measure;
    }
}
