package net.altoncook.measurelib.test;

import net.altoncook.measurelib.measure.Measure;
import net.altoncook.measurelib.measure.constant.Constants;
import org.junit.jupiter.api.Test;

import static net.altoncook.measurelib.test.Utils.*;
import static net.altoncook.measurelib.unit.derived.Units.Distance.*;
import static net.altoncook.measurelib.unit.derived.Units.ElectricCurrent.AMPERES;
import static net.altoncook.measurelib.unit.derived.Units.Mass.*;
import static net.altoncook.measurelib.unit.derived.Units.Temperature.*;
import static net.altoncook.measurelib.unit.derived.Units.Time.SECONDS;

class UnitTests {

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
    void addingAndSubtracting() {
        registerTest("addingAndSubtracting");

        var bob = CELSIUS.of(14);
        var timmy = CELSIUS.of(23);

        registerTestEquals("310 °C", bob.plus(timmy).in(CELSIUS).decimal());
        registerTestEquals("-282 °C", bob.minus(timmy).in(CELSIUS).decimal());

        registerTestEquals("37.0 °C", bob.plusDelta(timmy).in(CELSIUS).decimal());
        registerTestEquals("-9.00 °C", bob.minusDelta(timmy).in(CELSIUS).decimal());
        space();
    }

    @Test
    void multiplyingAndDividing() {
        registerTest("multiplyingAndDividing");

        var bobHeight = METERS.of(14);
        var timmyHeight = METERS.of(23);

        registerTestEquals("322 m^2", bobHeight.times(timmyHeight).decimal());
        registerTestEquals("0.609", bobHeight.dividedBy(timmyHeight).decimal());

        int numberOfBobs = 15;

        registerTestEquals("210 m", bobHeight.times(numberOfBobs).decimal());
        registerTestEquals("0.933 m", bobHeight.dividedBy(numberOfBobs).decimal());
        space();
    }

    @Test
    void multiplying() {
        registerTest("multiplying");

        var bobHeight = CELSIUS.of(14);
        var timmyHeight = CELSIUS.of(23);

        registerTestEquals("322 °C^2", bobHeight.times(timmyHeight).decimal());
        registerTestEquals("0.609", bobHeight.dividedBy(timmyHeight).decimal());

        int numberOfBobs = 15;

        registerTestEquals("210 °C", bobHeight.times(numberOfBobs).decimal());
        registerTestEquals("0.933 °C", bobHeight.dividedBy(numberOfBobs).decimal());
        space();
    }
}

