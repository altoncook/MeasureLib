package net.altoncook.measurelib.test;

import net.altoncook.measurelib.measure.ComplexMeasure;
import net.altoncook.measurelib.measure.Measure;
import net.altoncook.measurelib.unit.compound.CompoundUnit;
import net.altoncook.measurelib.unit.dimensions.DistanceUnit;
import net.altoncook.measurelib.unit.dimensions.MassUnit;
import org.junit.jupiter.api.Test;
import static net.altoncook.measurelib.test.Utils.registerTestEquals;
import static net.altoncook.measurelib.test.Utils.space;
import static net.altoncook.measurelib.unit.BasicUnits.*;
import static net.altoncook.measurelib.unit.BasicUnits.FEET;
import static net.altoncook.measurelib.unit.BasicUnits.INCHES;
import static net.altoncook.measurelib.unit.BasicUnits.MILLISECONDS;
import static net.altoncook.measurelib.unit.BasicUnits.SECONDS;

class UnitTest {

    @Test
    void testUnitToString() {

        // checks rounding and sig figs
        Measure<DistanceUnit> dist = INCHES.of(9.999);
        registerTestEquals("1.00 × 10^1 inches", dist.toString());
        registerTestEquals("9.999 × 10^0 inches", dist.sci(4));
        registerTestEquals("2.54 × 10^-1 meters", dist.in(METERS).toString());
        Measure<DistanceUnit> dist2 = FEET.of(10);
        registerTestEquals("1.00 × 10^1 feet", dist2.toString());
        registerTestEquals("1.00 × 10^1 feet", dist2.toString());
        registerTestEquals("1.20 × 10^2 inches", dist2.in(INCHES).toString());
        registerTestEquals("1.00 × 10^1 feet", dist2.in(FEET).toString());
        registerTestEquals("9.993246000 × 10^-3 seconds", MILLISECONDS.of(9.993246).in(SECONDS).sci(10));
        space();

        // TODO: add all units
        registerTestEquals("meter, meters (m)", METERS.toString());
        registerTestEquals("kilogram, kilograms (kg)", KILOGRAMS.toString());
        registerTestEquals("inch, inches (in)", INCHES.toString());
        registerTestEquals("foot, feet (ft)", FEET.toString());
        space();

        ComplexMeasure<MassUnit> bob = new ComplexMeasure<>(9867245, -80000000, GRAMS);
        System.out.println(bob);

        Measure<CompoundUnit> carSpeed = METERS.per(SECONDS.times(GRAMS)).of(234);

        System.out.println(carSpeed);
        System.out.println(METERS.per(GRAMS.times(SECONDS)));




    }
}
