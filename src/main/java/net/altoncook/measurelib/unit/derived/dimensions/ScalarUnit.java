package net.altoncook.measurelib.unit.derived.dimensions;

import net.altoncook.measurelib.unit.foundation.Unit;
import net.altoncook.measurelib.unit.foundation.convert.UnitConverter;

public class ScalarUnit extends Unit<ScalarUnit> {
    /**
     * Internal unit, please prefer to use the one inside {@link net.altoncook.measurelib.unit.derived.Units}.
     */
    public static final ScalarUnit UNIT_VALUE = new ScalarUnit("", "", "", null, UnitConverter.identity());

    public ScalarUnit(String name, String nameSingle, String symbol, UnitConverter converter) {
        this(name, nameSingle, symbol, UNIT_VALUE, converter);
    }

    private ScalarUnit(String name, String nameSingle, String symbol, ScalarUnit baseUnit, UnitConverter converter) {
        super(name, nameSingle, symbol, baseUnit, converter);
    }
}
