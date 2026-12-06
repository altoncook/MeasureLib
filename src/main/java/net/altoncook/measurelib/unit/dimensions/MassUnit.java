package net.altoncook.measurelib.unit.dimensions;

import net.altoncook.measurelib.unit.Unit;
import net.altoncook.measurelib.unit.convert.UnitConverter;

public class MassUnit extends Unit<MassUnit> {
    public static final MassUnit KILOGRAMS = new MassUnit("kilograms", "kilogram", "kg", null, UnitConverter.identity());

    public MassUnit(String name, String nameSingle, String symbol, UnitConverter converter) {
        this(name, nameSingle, symbol, KILOGRAMS, converter);
    }

    private MassUnit(String name, String nameSingle, String symbol, MassUnit baseUnit, UnitConverter converter) {
        super(name, nameSingle, symbol, baseUnit, converter);
    }
}
