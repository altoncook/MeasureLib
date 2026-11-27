package net.altoncook.measurelib.unit;

public record UnitConverter(
        UnitConverterFunction toBase,
        UnitConverterFunction fromBase,
        UnitConverterFunction toBaseDelta,
        UnitConverterFunction fromBaseDelta
) {
    public UnitConverter(UnitConverterFunction toBase, UnitConverterFunction fromBase) {
        this(toBase, fromBase, toBase, fromBase);
    }

    /**
     * Creates a UnitConverter with linear scaling.
     * @param scaleFactor factor that converts to base.
     */
    public static UnitConverter linear(double scaleFactor) {
        return new UnitConverter(
                i -> i * scaleFactor,
                i -> i / scaleFactor
        );
    }

    public static UnitConverter affine(double scaleFactor, double offsetToBase) {
        return new UnitConverter(
                val -> val * scaleFactor + offsetToBase,
                baseVal -> (baseVal - offsetToBase) / scaleFactor,
                val -> val * scaleFactor,       // Delta ignores offset
                baseVal -> baseVal / scaleFactor  // Delta ignores offset
        );
    }

    public static UnitConverter identity() {
        return new UnitConverter(i -> i, i -> i);
    }
}
