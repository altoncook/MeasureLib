package net.altoncook.measurelib.unit.dimensions;

import net.altoncook.measurelib.measure.Measure;
import net.altoncook.measurelib.unit.Unit;

public class DistanceUnit extends Unit {
    // TODO: include all base units inside of their own class for safety
    public static final DistanceUnit METERS = new DistanceUnit("meters", "meter", "m", null, 1);

    public DistanceUnit(String name, String nameSingle, String symbol, double scaleFactor) {
        this(name, nameSingle, symbol, METERS, scaleFactor);
    }

    private DistanceUnit(String name, String nameSingle, String symbol, DistanceUnit baseUnit, double scaleFactor) {
        super(name, nameSingle, symbol, baseUnit, scaleFactor);
    }

    public Measure<DistanceUnit> of(double magnitude) {
        return new Measure<>(magnitude, this);
    }
}
