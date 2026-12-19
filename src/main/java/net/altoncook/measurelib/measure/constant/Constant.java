package net.altoncook.measurelib.measure.constant;

public record Constant(String name, String symbol, double measure) {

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
