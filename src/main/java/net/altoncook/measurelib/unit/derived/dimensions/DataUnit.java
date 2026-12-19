package net.altoncook.measurelib.unit.derived.dimensions;

import net.altoncook.measurelib.unit.foundation.Unit;
import net.altoncook.measurelib.unit.foundation.convert.UnitConverter;

public class DataUnit extends Unit<DataUnit> {
    /**
     * Internal unit, please prefer to use the one inside {@link net.altoncook.measurelib.unit.derived.Units}.
     */
    public static final DataUnit UNIT_BYTES = new DataUnit("bytes", "byte", "B", null, UnitConverter.identity());

    public DataUnit(String name, String nameSingle, String symbol, UnitConverter converter) {
        this(name, nameSingle, symbol, UNIT_BYTES, converter);
    }

    private DataUnit(String name, String nameSingle, String symbol, DataUnit baseUnit, UnitConverter converter) {
        super(name, nameSingle, symbol, baseUnit, converter);
    }
}
