package com.grox.micontador;

/** Pure counter operations, kept separate so they can be tested without Android. */
public final class CounterLogic {
    private CounterLogic() {
        // Utility class.
    }

    public static int increment(int current) {
        return current == Integer.MAX_VALUE ? current : current + 1;
    }

    public static int decrement(int current) {
        return current == Integer.MIN_VALUE ? current : current - 1;
    }
}
