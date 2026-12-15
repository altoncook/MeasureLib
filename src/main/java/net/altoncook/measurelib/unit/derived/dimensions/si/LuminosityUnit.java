package net.altoncook.measurelib.unit.derived.dimensions.si;

import net.altoncook.measurelib.unit.foundation.Unit;
import net.altoncook.measurelib.unit.foundation.convert.UnitConverter;

public class LuminosityUnit extends Unit<LuminosityUnit> {
    /**
     * Internal unit, please prefer to use the one inside {@link net.altoncook.measurelib.unit.derived.Units}.
     */
    public static final LuminosityUnit UNIT_CANDELA = new LuminosityUnit("candelas", "candela", "cd", null, UnitConverter.identity());

    public LuminosityUnit(String name, String nameSingle, String symbol, UnitConverter converter) {
        this(name, nameSingle, symbol, UNIT_CANDELA, converter);
    }

    private LuminosityUnit(String name, String nameSingle, String symbol, LuminosityUnit baseUnit, UnitConverter converter) {
        super(name, nameSingle, symbol, baseUnit, converter);
    }
}
