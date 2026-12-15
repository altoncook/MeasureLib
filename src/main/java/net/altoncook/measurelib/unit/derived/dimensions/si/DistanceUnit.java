package net.altoncook.measurelib.unit.derived.dimensions.si;

import net.altoncook.measurelib.MeasureLib;
import net.altoncook.measurelib.unit.foundation.Unit;
import net.altoncook.measurelib.unit.foundation.convert.UnitConverter;

public class DistanceUnit extends Unit<DistanceUnit> {
    /**
     * Internal unit, please prefer to use the one inside {@link net.altoncook.measurelib.unit.derived.Units}.
     */
    public static final DistanceUnit UNIT_METERS = new DistanceUnit(findName(), findNameSingle(), "m", null, UnitConverter.identity());

    public DistanceUnit(String name, String nameSingle, String symbol, UnitConverter converter) {
        this(name, nameSingle, symbol, UNIT_METERS, converter);
    }

    private DistanceUnit(String name, String nameSingle, String symbol, DistanceUnit baseUnit, UnitConverter converter) {
        super(name, nameSingle, symbol, baseUnit, converter);
    }

    private static String findName() {
        return MeasureLib.style == MeasureLib.SpellingStyle.US ? "meters" : "metres";
    }

    private static String findNameSingle() {
        return MeasureLib.style == MeasureLib.SpellingStyle.US ? "meter" : "metre";
    }
}
