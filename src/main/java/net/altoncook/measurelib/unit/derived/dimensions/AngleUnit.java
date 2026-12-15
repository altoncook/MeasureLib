package net.altoncook.measurelib.unit.derived.dimensions;

import net.altoncook.measurelib.unit.foundation.Unit;
import net.altoncook.measurelib.unit.foundation.convert.UnitConverter;

public class AngleUnit extends Unit<AngleUnit> {
    /**
     * Internal unit, please prefer to use the one inside {@link net.altoncook.measurelib.unit.derived.Units}.
     */
    public static final AngleUnit UNIT_RADIANS = new AngleUnit("radians", "radian", "rad", null, UnitConverter.identity());

    public AngleUnit(String name, String nameSingle, String symbol, UnitConverter converter) {
        this(name, nameSingle, symbol, UNIT_RADIANS, converter);
    }

    private AngleUnit(String name, String nameSingle, String symbol, AngleUnit baseUnit, UnitConverter converter) {
        super(name, nameSingle, symbol, baseUnit, converter);
    }
}
