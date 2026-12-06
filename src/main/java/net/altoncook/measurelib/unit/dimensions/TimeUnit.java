package net.altoncook.measurelib.unit.dimensions;

import net.altoncook.measurelib.unit.Unit;
import net.altoncook.measurelib.unit.convert.UnitConverter;

public class TimeUnit extends Unit<TimeUnit> {
    public static final TimeUnit SECONDS = new TimeUnit("seconds", "second", "s", null, UnitConverter.identity());

    public TimeUnit(String name, String nameSingle, String symbol, UnitConverter converter) {
        this(name, nameSingle, symbol, SECONDS, converter);
    }

    private TimeUnit(String name, String nameSingle, String symbol, TimeUnit baseUnit, UnitConverter converter) {
        super(name, nameSingle, symbol, baseUnit, converter);
    }
}
