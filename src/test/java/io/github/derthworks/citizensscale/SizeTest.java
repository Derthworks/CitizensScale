package io.github.derthworks.citizensscale;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SizeTest {
    @Test
    void readsCommonWritings() {
        assertEquals(2.0, Size.parse("2"));
        assertEquals(0.5, Size.parse("0,5"));
        assertEquals(1.5, Size.parse("1.5x"));
        assertNull(Size.parse("big"));
        assertNull(Size.parse("NaN"));
        assertNull(Size.parse("Infinity"));
    }

    @Test
    void keepsToMinecraftLimits() {
        assertTrue(Size.allowed(0.0625));
        assertTrue(Size.allowed(16));
        assertFalse(Size.allowed(0.01));
        assertFalse(Size.allowed(0));
        assertFalse(Size.allowed(16.5));
    }

    @Test
    void printsShort() {
        assertEquals("2", Size.format(2));
        assertEquals("0.5", Size.format(0.5));
        assertEquals("0.0625", Size.format(0.0625));
    }
}
