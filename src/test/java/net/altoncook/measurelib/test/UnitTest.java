package net.altoncook.measurelib.test;

import net.altoncook.measurelib.measure.constant.Constants;
import net.altoncook.measurelib.measure.Measure;
import net.altoncook.measurelib.measure.notation.ScientificNotation;
import net.altoncook.measurelib.unit.foundation.compound.CompoundUnit;
import net.altoncook.measurelib.unit.derived.dimensions.ScalarUnit;
import net.altoncook.measurelib.unit.derived.dimensions.si.DistanceUnit;
import org.junit.jupiter.api.Test;

import static net.altoncook.measurelib.test.Utils.*;
import static net.altoncook.measurelib.unit.derived.Units.Distance.*;
import static net.altoncook.measurelib.unit.derived.Units.Mass.*;
import static net.altoncook.measurelib.unit.derived.Units.Scalar.PERCENT;
import static net.altoncook.measurelib.unit.derived.Units.Temperature.*;
import static net.altoncook.measurelib.unit.derived.Units.Time.*;

class UnitTest {

    @Test
    void testUnitToString() {
        // TODO: Do something to this to actually test things correctly

        // checks rounding and sig figs
        Measure<DistanceUnit> dist = INCHES.of(9.999);
        registerTestEquals("1.00 × 10^1 in", dist.sci());
        registerTestEquals("9.999 × 10^0 in", dist.sci(4));
        registerTestEquals("2.54 × 10^-1 m", dist.in(METERS).sci());
        Measure<DistanceUnit> dist2 = FEET.of(10);
        registerTestEquals("1.00 × 10^1 ft", dist2.sci());
        registerTestEquals("1.00 × 10^1 ft", dist2.sci());
        registerTestEquals("1.20 × 10^2 in", dist2.in(INCHES).sci());
        registerTestEquals("1.00 × 10^1 ft", dist2.in(FEET).sci());
        registerTestEquals("9.993246000 × 10^-3 s", MILLISECONDS.of(9.993246).in(SECONDS).sci(10));
        space();

        // TODO: Add all units?
        registerTestEquals("meter, meters (m)", METERS.toString());
        registerTestEquals("kilogram, kilograms (kg)", KILOGRAMS.toString());
        registerTestEquals("inch, inches (in)", INCHES.toString());
        registerTestEquals("foot, feet (ft)", FEET.toString());
        space();

        Measure<CompoundUnit> carSpeed = METERS.per(SECONDS.times(GRAMS)).of(234);

        System.out.println(carSpeed);
        var fish = METERS.per(GRAMS.times(SECONDS));

        System.out.println(ScientificNotation.format(12345, 10, Constants.PI, METERS, false));

        Measure<CompoundUnit> blob = new Measure<>(12345, fish, Constants.PI);

        System.out.println(ScientificNotation.format(blob, 3, true));
        System.out.println(ScientificNotation.format(blob, 3, false));
        System.out.println(blob.sci());

        Measure<DistanceUnit> foo = METERS.of(1);
        System.out.println(foo);

        Measure<DistanceUnit> bar = METERS.of(1, Constants.PI);
        System.out.println(bar.sci(3, true));

        Measure<ScalarUnit> hao = PERCENT.of(1234);
        System.out.println(hao.sci(true));
        var hun = METERS.of(1 / 100D);

        System.out.println(hun);

        System.out.println(hun.in(CENTIMETERS));

        var freezingPoint = KELVIN.of(273.15);

        System.out.println("kelvin: " + freezingPoint.sci(true));
        System.out.println("celsius: " + freezingPoint.in(CELSIUS).sci(true));
        System.out.println("fahrenheit: " + freezingPoint.in(FAHRENHEIT).sci(true));

        var boilingPoint = CELSIUS.of(100);

        System.out.println("kelvin: " + boilingPoint.in(KELVIN).sci(true));
        System.out.println("celsius: " + boilingPoint.in(CELSIUS).sci(true));
        System.out.println("fahrenheit: " + boilingPoint.in(FAHRENHEIT).sci(true));

        System.out.println("kelvin: " + boilingPoint.in(KELVIN).decimal());
        System.out.println("celsius: " + boilingPoint.in(CELSIUS).sci());
        System.out.println("fahrenheit: " + boilingPoint.in(FAHRENHEIT).sci());


    }
}
