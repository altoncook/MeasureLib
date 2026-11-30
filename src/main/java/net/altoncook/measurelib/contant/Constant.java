package net.altoncook.measurelib.contant;

public record Constant(
        String name,
        String symbol,
        double measure
) {

    public double get() {
        return this.measure;
    }

    public double normalize(double value) {
        return value * this.measure;
    }
}
