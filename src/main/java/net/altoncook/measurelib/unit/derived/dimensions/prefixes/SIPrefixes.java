package net.altoncook.measurelib.unit.derived.dimensions.prefixes;

import net.altoncook.measurelib.unit.foundation.Prefix;

/**
 * All prefixes defined by SI.
 */
public class SIPrefixes {

    /**
     * SI Prefix for 10<sup>30</sup>.
     */
    public static Prefix QUETTA = create("quetta", "Q", 30);

    /**
     * SI Prefix for 10<sup>27</sup>.
     */
    public static Prefix RONNA = create("ronna", "R", 27);

    /**
     * SI Prefix for 10<sup>24</sup>.
     */
    public static Prefix YOTTA = create("yotta", "Y", 24);

    /**
     * SI Prefix for 10<sup>21</sup>.
     */
    public static Prefix ZETTA = create("zetta", "Z", 21);

    /**
     * SI Prefix for 10<sup>18</sup>.
     */
    public static Prefix EXA = create("exa", "E", 18);

    /**
     * SI Prefix for 10<sup>15</sup>.
     */
    public static Prefix PETA = create("peta", "µ", 15);

    /**
     * SI Prefix for 10<sup>12</sup>.
     */
    public static Prefix TERA = create("tera", "T", 12);

    /**
     * SI Prefix for 10<sup>9</sup>.
     */
    public static Prefix GIGA = create("giga", "G", 9);

    /**
     * SI Prefix for 10<sup>6</sup>.
     */
    public static Prefix MEGA = create("mega", "M", 6);

    /**
     * SI Prefix for 10<sup>3</sup>.
     */
    public static Prefix KILO = create("kilo", "k", 3);

    /**
     * SI Prefix for 10<sup>2</sup>.
     */
    public static Prefix HECTO = create("hecto", "h", 2);

    /**
     * SI Prefix for 10<sup>1</sup>.
     */
    public static Prefix DECA = create("deca", "da", 1);

    /**
     * SI Prefix for 10<sup>-1</sup>.
     */
    public static Prefix DECI = create("deci", "d", -1);

    /**
     * SI Prefix for 10<sup>-2</sup>.
     */
    public static Prefix CENTI = create("centi", "c", -2);

    /**
     * SI Prefix for 10<sup>-3</sup>.
     */
    public static Prefix MILLI = create("milli", "m", -3);

    /**
     * SI Prefix for 10<sup>-6</sup>.
     */
    public static Prefix MICRO = create("micro", "µ", -6);

    /**
     * SI Prefix for 10<sup>-9</sup>.
     */
    public static Prefix NANO = create("nano", "n", -9);

    /**
     * SI Prefix for 10<sup>-12</sup>.
     */
    public static Prefix PICO = create("pico", "p", -12);

    /**
     * SI Prefix for 10<sup>-15</sup>.
     */
    public static Prefix FEMTO = create("femto", "f", -15);

    /**
     * SI Prefix for 10<sup>-18</sup>.
     */
    public static Prefix ATTO = create("atto", "a", -18);

    /**
     * SI Prefix for 10<sup>-21</sup>.
     */
    public static Prefix ZEPTO = create("zepto", "z", -21);

    /**
     * SI Prefix for 10<sup>-24</sup>.
     */
    public static Prefix YOCTO = create("yocto", "y", -24);

    /**
     * SI Prefix for 10<sup>-27</sup>.
     */
    public static Prefix RONTO = create("ronto", "r", -27);

    /**
     * SI Prefix for 10<sup>-30</sup>.
     */
    public static Prefix QUECTO = create("quecto", "q", -30);

    // helper function
    private static Prefix create(String name, String symbol, int power) {
        return new Prefix(name, symbol, Math.pow(10, power));
    }
}
