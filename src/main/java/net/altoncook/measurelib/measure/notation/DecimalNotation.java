package net.altoncook.measurelib.measure.notation;

import net.altoncook.measurelib.measure.Measure;
import net.altoncook.measurelib.measure.constant.Constant;
import net.altoncook.measurelib.unit.foundation.Unit;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

public class DecimalNotation {
    // I could probably make a common notation class but that seems like work

    public static final String FORMAT = "%s %s";
    public static final String FORMAT_CONSTANT = "%s %s %s";

    public static String format(double value, int sigFigs, Constant constant, Unit<?> unit, boolean useSymbols) {
        // Unit representation to use
        String unitRep;
        if (useSymbols) {
            unitRep = unit.symbol;
        } else {
            if (Math.abs(Math.abs(value) - 1) < 1e-12) {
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

            return FORMAT_CONSTANT.formatted(convertToString(value, sigFigs), constantRep, unitRep);
        } else {
            return FORMAT.formatted(convertToString(value, sigFigs), unitRep);
        }
    }

    public static String format(Measure<?> measure, int sigFigs, boolean useSymbols) {
        return format(measure.get(), sigFigs, measure.getConstant(), measure.getUnit(), useSymbols);
    }

    private static String convertToString(double value, int sigFigs) {
        // kinda hideous code here

        if (Double.isNaN(value) || Double.isInfinite(value)) {
            return Double.toString(value);
        }

        // hardcode rounding behavior for 0
        if (value == 0.0) {
            return "0" + (sigFigs > 1 ? "." + "0".repeat(sigFigs - 1) : "");
        }

        BigDecimal bd = BigDecimal.valueOf(value)
                .round(new MathContext(sigFigs, RoundingMode.HALF_UP));

        int exponent = bd.precision() - bd.scale() - 1;
        int targetScale = sigFigs - 1 - exponent;

        if (targetScale > 0) {
            bd = bd.setScale(targetScale, RoundingMode.HALF_UP);
        }
        return bd.toPlainString();
    }
}
