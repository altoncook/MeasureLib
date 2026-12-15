package net.altoncook.measurelib.unit.derived.dimensions.si;

import net.altoncook.measurelib.unit.foundation.Unit;
import net.altoncook.measurelib.unit.foundation.convert.UnitConverter;

public class ElectricCurrentUnit extends Unit<ElectricCurrentUnit> {
    /**
     * Internal unit, please prefer to use the one inside {@link net.altoncook.measurelib.unit.derived.Units}.
     */
    public static final ElectricCurrentUnit UNIT_AMPERES = new ElectricCurrentUnit("amperes", "ampere", "A", null, UnitConverter.identity());

    public ElectricCurrentUnit(String name, String nameSingle, String symbol, UnitConverter converter) {
        this(name, nameSingle, symbol, UNIT_AMPERES, converter);
    }

    private ElectricCurrentUnit(String name, String nameSingle, String symbol, ElectricCurrentUnit baseUnit, UnitConverter converter) {
        super(name, nameSingle, symbol, baseUnit, converter);
    }
}
