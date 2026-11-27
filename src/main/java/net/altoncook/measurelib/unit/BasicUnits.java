package net.altoncook.measurelib.unit;

import net.altoncook.measurelib.unit.dimensions.*;

public class BasicUnits {
    // TODO: add easier way to build units off of each other, like having feet just be defined as 12 inches
    public static final RealUnit VALUE = new RealUnit("", "", "", null, 1);
    public static final RealUnit PI_UNITS = new RealUnit("π", "π", "π", VALUE, Math.PI);

    public static final ImagnaryUnit IMAGINARY = new ImagnaryUnit("i", "i", "i", null, 1);

    public static final DistanceUnit METERS = DistanceUnit.METERS;
    public static final DistanceUnit CENTIMETERS = new DistanceUnit("centimeters", "centimeters", "cm", 1 / 100D);
    public static final DistanceUnit FEET = new DistanceUnit("feet", "foot", "ft", 0.3048D);
    public static final DistanceUnit INCHES = new DistanceUnit("inches", "inch", "in", 0.0254D);


    public static final MassUnit KILOGRAMS = new MassUnit("kilograms", "kilogram", "kg", null, 1);
    public static final MassUnit GRAMS = new MassUnit("grams", "gram", "g", KILOGRAMS, 1 / 1000D);

    public static final TimeUnit SECONDS = new TimeUnit("seconds", "second", "s", null, 1);
    public static final TimeUnit MILLISECONDS = new TimeUnit("milliseconds", "milliseconds", "ms", SECONDS, 1 / 1000D);
    public static final TimeUnit MINUTES = new TimeUnit("minutes", "minute", "min", SECONDS, 60);

    private BasicUnits() {
    }

}
