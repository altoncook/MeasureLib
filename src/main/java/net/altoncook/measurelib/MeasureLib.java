package net.altoncook.measurelib;

/**
 * Class for library wide config.
 */
public class MeasureLib {
    public static SpellingStyle style = SpellingStyle.US; // must be changed before any usage of the library to stay safe

    /**
     * way of spelling certain units and words, Ex. meter / metre, or liter / litre
     */
    public enum SpellingStyle {
        US, // spelling used in the US
        UK; // spelling used in the UK and most other English-speaking countries
    }

}
