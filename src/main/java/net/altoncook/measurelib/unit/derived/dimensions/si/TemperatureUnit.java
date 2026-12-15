package net.altoncook.measurelib.unit.derived.dimensions.si;

import net.altoncook.measurelib.unit.foundation.Unit;
import net.altoncook.measurelib.unit.foundation.convert.UnitConverter;

public class TemperatureUnit extends Unit<TemperatureUnit> {
    /**
     * Internal unit, please prefer to use the one inside {@link net.altoncook.measurelib.unit.derived.Units}.
     */
    public static final TemperatureUnit UNIT_KELVIN = new TemperatureUnit("kelvin", "kelvin", "K", null, UnitConverter.identity());

    public TemperatureUnit(String name, String nameSingle, String symbol, UnitConverter converter) {
        this(name, nameSingle, symbol, UNIT_KELVIN, converter);
    }

    private TemperatureUnit(String name, String nameSingle, String symbol, TemperatureUnit baseUnit, UnitConverter converter) {
        super(name, nameSingle, symbol, baseUnit, converter);
    }
}
