package net.altoncook.measurelib.unit.derived;

import net.altoncook.measurelib.measure.constant.Constants;
import net.altoncook.measurelib.unit.derived.dimension.AngleUnit;
import net.altoncook.measurelib.unit.derived.dimension.DataUnit;
import net.altoncook.measurelib.unit.derived.dimension.ScalarUnit;
import net.altoncook.measurelib.unit.derived.dimension.si.*;
import net.altoncook.measurelib.unit.derived.prefixes.SIPrefixes;
import net.altoncook.measurelib.unit.foundation.convert.UnitConverter;

public class Units {
    // TODO: Add easier way to build units off of each other, like having feet just be defined as 12 inches

    private Units() {
    }

    public static class Amount {
        public static final AmountUnit MOLES = AmountUnit.UNIT_MOLES;
    }

    public static class Distance {
        public static final DistanceUnit METERS = DistanceUnit.UNIT_METERS;

        public static final DistanceUnit KILOMETER = SIPrefixes.KILO.applyTo(METERS, DistanceUnit::new);
        public static final DistanceUnit CENTIMETERS = SIPrefixes.CENTI.applyTo(METERS, DistanceUnit::new);
        public static final DistanceUnit CENTIMETRES = CENTIMETERS;
        public static final DistanceUnit MILLIMETERS = SIPrefixes.MILLI.applyTo(METERS, DistanceUnit::new);
        public static final DistanceUnit MILLIMETRES = MILLIMETERS;
        public static final DistanceUnit METRES = METERS;
        public static final DistanceUnit INCHES = new DistanceUnit("inches", "inch", "in", UnitConverter.linear(0.0254D));
        public static final DistanceUnit FEET = new DistanceUnit("feet", "foot", "ft", UnitConverter.linear(0.3048D));
        public static final DistanceUnit MILE = new DistanceUnit("miles", "mile", "mi", UnitConverter.linear(1609.344D));
    }

    public static class ElectricCurrent {
        public static final ElectricCurrentUnit AMPERES = ElectricCurrentUnit.UNIT_AMPERES;
    }

    public static class Luminosity {
        public static final LuminosityUnit CANDELAS = LuminosityUnit.UNIT_CANDELA;
    }

    public static class Mass {
        public static final MassUnit KILOGRAMS = MassUnit.UNIT_KILOGRAMS;

        public static final MassUnit GRAMS = new MassUnit("grams", "gram", "g", UnitConverter.linear(1 / 1000D));
        public static final MassUnit MILLIGRAMS = SIPrefixes.MILLI.applyTo(GRAMS, MassUnit::new); // might not work idk
    }

    public static class Temperature {
        public static final TemperatureUnit KELVIN = TemperatureUnit.UNIT_KELVIN;

        public static final TemperatureUnit CELSIUS = new TemperatureUnit("degree Celsius", "degree Celsius", "°C", UnitConverter.affine(1, 273.15D));

        public static final TemperatureUnit FAHRENHEIT = new TemperatureUnit("degree Fahrenheit", "degree Fahrenheit", "°F", UnitConverter.affine(5 / 9D, 273.15 - (32D * 5D / 9D)));
    }

    public static class Time {
        public static final TimeUnit SECONDS = TimeUnit.UNIT_SECONDS;

        public static final TimeUnit MILLISECONDS = SIPrefixes.MILLI.applyTo(SECONDS, TimeUnit::new);
        public static final TimeUnit MINUTES = new TimeUnit("minutes", "minute", "min", UnitConverter.linear(60));
        public static final TimeUnit HOURS = new TimeUnit("hours", "hour", "h", UnitConverter.linear(60 * 60));
    }

    public static class Data {
        public static final DataUnit BYTES = DataUnit.UNIT_BYTES;

        public static final DataUnit KILOBYTES = SIPrefixes.KILO.applyTo(BYTES, DataUnit::new);
        public static final DataUnit MEGABYTES = SIPrefixes.MEGA.applyTo(BYTES, DataUnit::new);
        public static final DataUnit GIGABYTES = SIPrefixes.GIGA.applyTo(BYTES, DataUnit::new);
        public static final DataUnit TERABYTES = SIPrefixes.TERA.applyTo(BYTES, DataUnit::new);

        public static final DataUnit BITS = new DataUnit("bits", "bit", "b", UnitConverter.linear(1 / 8D));
        public static final DataUnit MEGABITS = SIPrefixes.MEGA.applyTo(BITS, DataUnit::new);
        public static final DataUnit GIGABITS = SIPrefixes.GIGA.applyTo(BITS, DataUnit::new);
    }

    public static class Angle {
        public static final AngleUnit RADIANS = AngleUnit.UNIT_RADIANS;

        public static final AngleUnit TURNS = new AngleUnit("turns", "turn", "tr", UnitConverter.linear(Constants.TAU.get()));
        public static final AngleUnit DEGREES = new AngleUnit("degrees", "degree", "°", UnitConverter.linear(Constants.TAU.get() / 360));
    }

    // TODO: turn scalar into foundation
    public static class Scalar {
        public static final ScalarUnit VALUE = ScalarUnit.UNIT_VALUE;

        public static final ScalarUnit PERCENT = new ScalarUnit("percent", "percent", "%", UnitConverter.linear(1 / 100D));
    }
}
