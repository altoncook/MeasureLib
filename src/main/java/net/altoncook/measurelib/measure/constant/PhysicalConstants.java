package net.altoncook.measurelib.measure.constant;

import net.altoncook.measurelib.measure.Measure;
import net.altoncook.measurelib.unit.foundation.compound.CompoundUnit;

import static net.altoncook.measurelib.unit.derived.Units.Distance.METERS;
import static net.altoncook.measurelib.unit.derived.Units.Mass.KILOGRAMS;
import static net.altoncook.measurelib.unit.derived.Units.Time.SECONDS;

public class PhysicalConstants {
    /**
     * Speed of Light, C.
     */
    public static final Measure<CompoundUnit> SPEED_OF_LIGHT = METERS.per(SECONDS).of(299792458);

    /**
     * Gravitational Constant, G.
     */
    public static final Measure<CompoundUnit> GRAVITATIONAL_CONSTANT = METERS.cubed().per(KILOGRAMS.times(SECONDS.squared())).of(6.6743e-11);

    /**
     * Planck Constant, h.
     */
    public static final Measure<CompoundUnit> PLANCK_CONSTANT = KILOGRAMS.times(METERS.squared()).per(SECONDS).of(6.62607015e-34);

    /**
     * Reduced Planck Constant, ħ.
     */
    public static final Measure<CompoundUnit> REDUCED_PLANCK_CONSTANT = KILOGRAMS.times(METERS.squared()).per(SECONDS).of(6.62607015e-34 / Constants.TAU.get());
}
