package io.github.realcloudypanda.plugin;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlaytimeTest {
    @Test
    void formatsMinutesAndHours() {
        assertEquals("0m", Playtime.format(1_199));
        assertEquals("59m", Playtime.format(59 * 1_200));
        assertEquals("2h 5m", Playtime.format(125 * 1_200));
        assertEquals("0m", Playtime.format(-1));
    }
}
