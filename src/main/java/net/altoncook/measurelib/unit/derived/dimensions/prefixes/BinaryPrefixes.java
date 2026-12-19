package net.altoncook.measurelib.unit.derived.dimensions.prefixes;

import net.altoncook.measurelib.unit.foundation.Prefix;

/**
 * Prefixes with powers of 1024. useful when using binary over base 10, for example with digital information.
 */
public class BinaryPrefixes {

    /**
     * Prefix for 1024<sup>1</sup>. It is equal to 2<sup>10</sup>.
     */
    public static Prefix KIBI = create("kibi", "Ki", 1);

    /**
     * Prefix for 1024<sup>2</sup>. It is equal to 2<sup>20</sup>.
     */
    public static Prefix MEBI = create("mebi", "Mi", 2);

    /**
     * Prefix for 1024<sup>3</sup>. It is equal to 2<sup>30</sup>.
     */
    public static Prefix GIBI = create("gibi", "Gi", 3);

    /**
     * Prefix for 1024<sup>4</sup>. It is equal to 2<sup>40</sup>.
     */
    public static Prefix TEBI = create("tebi", "Ti", 4);

    /**
     * Prefix for 1024<sup>5</sup>. It is equal to 2<sup>50</sup>.
     */
    public static Prefix PEBI = create("pebi", "Pi", 5);

    /**
     * Prefix for 1024<sup>6</sup>. It is equal to 2<sup>60</sup>.
     */
    public static Prefix EXBI = create("exbi", "Ei", 6);

    /**
     * Prefix for 1024<sup>7</sup>. It is equal to 2<sup>70</sup>.
     */
    public static Prefix ZEBI = create("zebi", "Zi", 7);

    /**
     * Prefix for 1024<sup>8</sup>. It is equal to 2<sup>80</sup>.
     */
    public static Prefix YOBI = create("yobi", "Yi", 8);

    /**
     * Prefix for 1024<sup>9</sup>. It is equal to 2<sup>90</sup>.
     */
    public static Prefix ROBI = create("robi", "Ri", 9);

    /**
     * Prefix for 1024<sup>10</sup>. It is equal to 2<sup>100</sup>.
     */
    public static Prefix QUEBI = create("quebi", "Qi", 10);

    private static Prefix create(String name, String symbol, int power) {
        return new Prefix(name, symbol, Math.pow(1024, power));
    }
}
