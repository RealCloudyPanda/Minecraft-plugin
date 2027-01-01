package io.github.realcloudypanda.plugin;

/** Turns the server's tick counter (20 per second) into readable time. */
final class Playtime {
    private static final int TICKS_PER_MINUTE = 20 * 60;

    private Playtime() {}

    static String format(int ticks) {
        int minutes = Math.max(0, ticks) / TICKS_PER_MINUTE;
        return minutes < 60 ? minutes + "m" : minutes / 60 + "h " + minutes % 60 + "m";
    }
}
