package net.altoncook.measurelib.unit.derived.dimensions.si;

import net.altoncook.measurelib.unit.foundation.Unit;
import net.altoncook.measurelib.unit.foundation.convert.UnitConverter;

public class MassUnit extends Unit<MassUnit> {
    /**
     * Internal unit, please prefer to use the one inside {@link net.altoncook.measurelib.unit.derived.Units}.
     */
    public static final MassUnit UNIT_KILOGRAMS = new MassUnit("kilograms", "kilogram", "kg", null, UnitConverter.identity());

    public MassUnit(String name, String nameSingle, String symbol, UnitConverter converter) {
        this(name, nameSingle, symbol, UNIT_KILOGRAMS, converter);
    }

    private MassUnit(String name, String nameSingle, String symbol, MassUnit baseUnit, UnitConverter converter) {
        super(name, nameSingle, symbol, baseUnit, converter);
    }
}
