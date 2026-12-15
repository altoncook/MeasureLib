package net.altoncook.measurelib.unit.derived.dimensions.si;

import net.altoncook.measurelib.unit.foundation.Unit;
import net.altoncook.measurelib.unit.foundation.convert.UnitConverter;

public class AmountUnit extends Unit<AmountUnit> {
    /**
     * Internal unit, please prefer to use the one inside {@link net.altoncook.measurelib.unit.derived.Units}.
     */
    public static final AmountUnit UNIT_MOLES = new AmountUnit("moles", "mole", "mol", null, UnitConverter.identity());

    public AmountUnit(String name, String nameSingle, String symbol, UnitConverter converter) {
        this(name, nameSingle, symbol, UNIT_MOLES, converter);
    }

    private AmountUnit(String name, String nameSingle, String symbol, AmountUnit baseUnit, UnitConverter converter) {
        super(name, nameSingle, symbol, baseUnit, converter);
    }
}
