package net.altoncook.measurelib.test;

import net.altoncook.measurelib.measure.Measure;
import net.altoncook.measurelib.measure.constant.Constants;
import net.altoncook.measurelib.measure.function.derived.AddFunction;
import net.altoncook.measurelib.measure.function.derived.MathFunctions;
import org.junit.jupiter.api.Test;

import static net.altoncook.measurelib.test.Utils.*;
import static net.altoncook.measurelib.unit.derived.Units.Distance.*;
import static net.altoncook.measurelib.unit.derived.Units.ElectricCurrent.AMPERES;
import static net.altoncook.measurelib.unit.derived.Units.Mass.*;
import static net.altoncook.measurelib.unit.derived.Units.Temperature.*;
import static net.altoncook.measurelib.unit.derived.Units.Time.SECONDS;

class UnitTest {

    @Test
    void rounding() {
        registerTest("rounding");
        var dist = METERS.of(9.999);
        registerTestEquals("1.00 × 10^1 m", dist.sci(3));
        registerTestEquals("9.999 × 10^0 m", dist.sci(4));
        space();

        registerTestEquals("10.0 m", dist.decimal(3));
        registerTestEquals("9.999 m", dist.decimal(4));
        space();
    }

    @Test
    void unitToString() {
        registerTest("unitToString");
        registerTestEquals("meters, meter (m)", METERS.toString());
        registerTestEquals("kilograms, kilogram (kg)", KILOGRAMS.toString());
        registerTestEquals("amperes, ampere (A)", AMPERES.toString());
        registerTestEquals("feet, foot (ft)", FEET.toString());
        space();
    }

    @Test
    void temperature() {
        registerTest("temperature");

        var freezingTemp = KELVIN.of(273.15);
        registerTestEquals("273.15 K", freezingTemp.in(KELVIN).decimal(5));
        registerTestEquals("0.0000 °C", freezingTemp.in(CELSIUS).decimal(5));
        registerTestEquals("32.000 °F", freezingTemp.in(FAHRENHEIT).decimal(5));
        space();

        var boilingTemp = CELSIUS.of(100);
        registerTestEquals("373.15 K", boilingTemp.in(KELVIN).decimal(5));
        registerTestEquals("100.00 °C", boilingTemp.in(CELSIUS).decimal(5));
        registerTestEquals("212.00 °F", boilingTemp.in(FAHRENHEIT).decimal(5));
        space();

        var roomTemp = CELSIUS.of(20);
        registerTestEquals("293.15 K", roomTemp.in(KELVIN).decimal(5));
        registerTestEquals("20.000 °C", roomTemp.in(CELSIUS).decimal(5));
        registerTestEquals("68.000 °F", roomTemp.in(FAHRENHEIT).decimal(5));
        space();
    }

    @Test
    void compoundUnit() {
        registerTest("compoundUnit");

        var carSpeedPerGram = METERS.per(SECONDS.times(GRAMS)).of(234);
        var TruckSpeedPerGram = METERS.per(GRAMS.times(SECONDS)).of(234);
        registerTestEquals("234 m / (s·g)", carSpeedPerGram.decimal());
        registerTestEquals("234 m / (s·g)", TruckSpeedPerGram.decimal());

        space();

        var blob = new Measure<>(12345, KILOMETER.per(KILOGRAMS), Constants.PI);
        registerTestEquals("12300 π km / kg", blob.decimal(true));
        registerTestEquals("12300 pi kilometers per kilogram", blob.decimal(false));
        space();
    }

    @Test
    void functions() {
        registerTest("functions");

        var boxLength = METERS.of(1.5);
        var deskLength = METERS.of(6.0);

        registerTestEquals("7.50 m", MathFunctions.ADD.apply(boxLength, deskLength).decimal());
        registerTestEquals("-4.50 m", MathFunctions.SUBTRACT.apply(boxLength, deskLength).decimal());
        registerTestEquals("9.00 m", MathFunctions.MULTIPLY.apply(boxLength, deskLength).decimal());
        registerTestEquals("0.250 m", MathFunctions.DIVIDE.apply(boxLength, deskLength).decimal());
        space();

        var bobHeight = METERS.of(1.4);
        var timmyHeight = CENTIMETERS.of(1);

        registerTestEquals("1.41 m", MathFunctions.ADD.apply(bobHeight, timmyHeight).decimal());
        space();

        var timmyWeight = MILLIGRAMS.of(142);

        registerTestEquals(null, MathFunctions.ADD.apply(timmyWeight, timmyHeight));

    }
}
