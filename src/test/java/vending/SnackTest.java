package vending;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SnackTest {

    @Test
    void testSnackProperties() {
        Snack snack = new Snack("Coke", 100, 5);

        assertEquals("Coke", snack.getName());
        assertEquals(100, snack.getPrice());
        assertEquals(5, snack.getQuantity());
    }

    @Test
    void testDispense() {
        Snack snack = new Snack("Coke", 100, 5);

        assertTrue(snack.dispense());
        assertEquals(4, snack.getQuantity());
    }

    @Test
    void testEmptySnack() {
        Snack snack = new Snack("Snickers", 125, 0);

        assertFalse(snack.dispense());
        assertEquals(0, snack.getQuantity());
    }

    @Test
    void testInvalidSnack() {
        assertThrows(IllegalArgumentException.class,
                () -> new Snack("Coke", 100, -1));

        assertThrows(IllegalArgumentException.class,
                () -> new Snack("Coke", -100, 5));
    }
}
