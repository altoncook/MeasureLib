package net.altoncook.measurelib.notation;

import net.altoncook.measurelib.contant.Constant;
import net.altoncook.measurelib.unit.Unit;

public class ScientificNotation {

   /* /**
     * turns
     * @param value Value to convert into scientific notation
     * @param sigFigs Number of significant figures to output with.
     * @param constant
     * @param unit
     * @param useSymbols
     * @return
     */
    public static String format(double value, int sigFigs, Constant constant, Unit unit, boolean useSymbols) {

        return null;
    }

    private static int getExponent(double value) {
        return (int) Math.floor(Math.log10(Math.abs(value)));
    }
}
