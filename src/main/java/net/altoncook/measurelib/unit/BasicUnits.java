package net.altoncook.measurelib.unit;

import net.altoncook.measurelib.unit.convert.UnitConverter;
import net.altoncook.measurelib.unit.dimensions.DistanceUnit;
import net.altoncook.measurelib.unit.dimensions.MassUnit;
import net.altoncook.measurelib.unit.dimensions.TimeUnit;

public class BasicUnits {
    // TODO: add easier way to build units off of each other, like having feet just be defined as 12 inches

    public static final DistanceUnit CENTIMETERS = new DistanceUnit("centimeters", "centimeters", "cm", UnitConverter.linear(1 / 100D));
    public static final DistanceUnit METERS = DistanceUnit.METERS;
    public static final DistanceUnit INCHES = new DistanceUnit("inches", "inch", "in", UnitConverter.linear(0.0254D));
    public static final DistanceUnit FEET = new DistanceUnit("feet", "foot", "ft", UnitConverter.linear(0.3048D));

    public static final MassUnit KILOGRAMS = MassUnit.KILOGRAMS;
    public static final MassUnit GRAMS = new MassUnit("grams", "gram", "g", UnitConverter.linear(1 / 1000D));

    public static final TimeUnit MILLISECONDS = new TimeUnit("milliseconds", "milliseconds", "ms", UnitConverter.linear(1 / 1000D));
    public static final TimeUnit SECONDS = TimeUnit.SECONDS;
    public static final TimeUnit MINUTES = new TimeUnit("minutes", "minute", "min", UnitConverter.linear(60));
    public static final TimeUnit HOURS = new TimeUnit("hours", "hour", "h", UnitConverter.linear(60 * 60));

    private BasicUnits() {
    }
}
