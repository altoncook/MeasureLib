package net.altoncook.measurelib.measure.notation;

import net.altoncook.measurelib.measure.Measure;
import net.altoncook.measurelib.measure.constant.Constant;
import net.altoncook.measurelib.unit.foundation.Unit;

public class ScientificNotation {
    public static final String FORMAT = "%s × 10^%s %s";
    public static final String FORMAT_CONSTANT = "%s × 10^%s %s %s";

    /**
     * @param rawValue   Value to convert into scientific notation.
     * @param sigFigs    Number of significant figures to output with.
     * @param constant   Constant for the value to be expressed as. this does not change the output value, can be null if there is not a constant
     * @param unit       Unit of the number.
     * @param useSymbols Whether to use unit symbols or name.
     * @return string representation of scientific notation.
     */
    public static String format(double rawValue, int sigFigs, Constant constant, Unit<?> unit, boolean useSymbols) {
        int exponent = getExponent(rawValue);
        double value = getScaledValue(rawValue, exponent, sigFigs);

        // If the rounding made value -10 or 10, recalculate to keep it below
        if (Math.abs(value) >= 10D) {
            value /= 10D;
            exponent++;
        }

        // Unit representation to use
        String unitRep;
        if (useSymbols) {
            unitRep = unit.symbol;
        } else {
            if (Math.abs(Math.abs(rawValue) - 1) < 1e-12) {
                unitRep = unit.nameSingle;
            } else {
                unitRep = unit.name;
            }
        }

        if (constant != null) {
            // Constant representation to use
            String constantRep;
            if (useSymbols) {
                constantRep = constant.symbol;
            }
            else {
                constantRep = constant.name;
            }

            return FORMAT_CONSTANT.formatted(convertToString(value, sigFigs), exponent, constantRep, unitRep);
        } else {
            return FORMAT.formatted(convertToString(value, sigFigs), exponent, unitRep);
        }
    }

    public static String format(Measure<?> measure, int sigFigs, boolean useSymbols) {
        return format(measure.get(), sigFigs, measure.getConstant(), measure.getUnit(), useSymbols);
    }

    public static String format(Measure<?> measure) {
        return format(measure, 3, shouldUseSymbols(measure.getUnit()));
    }

    public static String format(Measure<?> measure, int sigFigs) {
        return format(measure, sigFigs, shouldUseSymbols(measure.getUnit()));
    }

    public static boolean shouldUseSymbols(Unit<?> unit) {
        return unit.name.length() >= 15;
    }

    private static int getExponent(double value) {
        // Return 0 if the value is "weird"
        if (value == 0.0 || Double.isNaN(value) || Double.isInfinite(value)) return 0;

        // first, ignore the sign of the value, then convert it to the number that when ten is raised to it, you get the value, then floor it to get the greatest exponent that is an integer.
        return (int) Math.floor(Math.log10(Math.abs(value)));
    }

    private static double getScaledValue(double value, int exponent, int sigFigs) {
        double scaledValue = value / (Math.pow(10, exponent));
        return roundToSigFigs(scaledValue, sigFigs);
    }

    private static double roundToSigFigs(double value, int sigFigs) {
        if (value == 0.0 || Double.isNaN(value) || Double.isInfinite(value)) return value;
        double scale = Math.pow(10, sigFigs - 1 - Math.floor(Math.log10(Math.abs(value))));
        return Math.round(value * scale) / scale;
    }

    private static String convertToString(double value, int sigFigs) {
        return ("%." + sigFigs + "g").formatted(value);
    }
}
