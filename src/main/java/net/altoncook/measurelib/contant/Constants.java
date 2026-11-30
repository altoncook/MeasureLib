package net.altoncook.measurelib.contant;

public class Constants {
    /**
     * Pi, equal to the ratio of any circle's circumference to its diameter.
     */
    public static final Constant PI = new Constant("pi", "π", Math.PI);
    /**
     * Tau, equal to the ratio of any circle's circumference to its radius. It is equivalent to 2 pi.
     */
    public static final Constant TAU = new Constant("tau", "τ", PI.get() * 2);
    /**
     * Euler's number (e), equal to (1 + 1/<i>n</i>)<sup><i>n</i></sup> as <i>n</i> grows to infinity.
     */
    public static final Constant E = new Constant("Euler's number", "e", Math.E);
    /**
     * The golden ratio (&phi;), equal to (1 + &radic;5) / 2.
     * */
    public static final Constant PHI = new Constant("golden ratio", "φ", (1 + Math.sqrt(5)) / 2);

    private Constants() {}
}
