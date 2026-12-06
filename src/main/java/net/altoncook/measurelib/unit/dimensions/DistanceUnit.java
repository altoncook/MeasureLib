package net.altoncook.measurelib.unit.dimensions;

import net.altoncook.measurelib.unit.Unit;
import net.altoncook.measurelib.unit.convert.UnitConverter;

public class DistanceUnit extends Unit<DistanceUnit> {
    public static final DistanceUnit METERS = new DistanceUnit("meters", "meter", "m", null, UnitConverter.identity());

    public DistanceUnit(String name, String nameSingle, String symbol, UnitConverter converter) {
        this(name, nameSingle, symbol, METERS, converter);
    }

    private DistanceUnit(String name, String nameSingle, String symbol, DistanceUnit baseUnit, UnitConverter converter) {
        super(name, nameSingle, symbol, baseUnit, converter);
    }
}
