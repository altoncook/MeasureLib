package net.altoncook.measurelib.unit.derived;

import net.altoncook.measurelib.unit.foundation.Prefix;

/**
 * All prefixes defined by SI.
 */
public class SIPrefixes {
    public static Prefix QUETTA = create("quetta", "Q", 30);
    public static Prefix RONNA = create("ronna", "R", 27);
    public static Prefix YOTTA = create("yotta", "Y", 24);
    public static Prefix ZETTA = create("zetta", "Z", 21);
    public static Prefix EXA = create("exa", "E", 18);
    public static Prefix PETA = create("peta", "µ", 15);
    public static Prefix TERA = create("tera", "T", 12);
    public static Prefix GIGA = create("giga", "G", 9);
    public static Prefix MEGA = create("mega", "M", 6);
    public static Prefix KILO = create("kilo", "k", 3);
    public static Prefix HECTO = create("hecto", "h", 2);
    public static Prefix DECA = create("deca", "da", 1);
    public static Prefix DECI = create("deci", "d", -1);
    // 0th power
    public static Prefix CENTI = create("centi", "c", -2);
    public static Prefix MILLI = create("milli", "m", -3);
    public static Prefix MICRO = create("micro", "µ", -6);
    public static Prefix NANO = create("nano", "n", -9);
    public static Prefix PICO = create("pico", "p", -12);
    public static Prefix FEMTO = create("femto", "f", -15);
    public static Prefix ATTO = create("atto", "a", -18);
    public static Prefix ZEPTO = create("zepto", "z", -21);
    public static Prefix YOCTO = create("yocto", "y", -24);
    public static Prefix RONTO = create("ronto", "r", -27);
    public static Prefix QUECTO = create("quecto", "q", -30);

    public static Prefix create(String name, String symbol, int power) {
        return new Prefix(name, symbol, Math.pow(10, power));
    }
}
