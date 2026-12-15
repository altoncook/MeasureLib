package net.altoncook.measurelib.unit.derived.dimensions.si;

import net.altoncook.measurelib.unit.foundation.Unit;
import net.altoncook.measurelib.unit.foundation.convert.UnitConverter;

public class TimeUnit extends Unit<TimeUnit> {
    /**
     * Internal unit, please prefer to use the one inside {@link net.altoncook.measurelib.unit.derived.Units}.
     */
    public static final TimeUnit UNIT_SECONDS = new TimeUnit("seconds", "second", "s", null, UnitConverter.identity());

    public TimeUnit(String name, String nameSingle, String symbol, UnitConverter converter) {
        this(name, nameSingle, symbol, UNIT_SECONDS, converter);
    }

    private TimeUnit(String name, String nameSingle, String symbol, TimeUnit baseUnit, UnitConverter converter) {
        super(name, nameSingle, symbol, baseUnit, converter);
    }
}
