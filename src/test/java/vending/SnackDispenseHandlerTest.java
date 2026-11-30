package vending;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SnackDispenseHandlerTest {

    @Test
    void testDispenseSnack() {
        Snack coke = new Snack("Coke", 100, 5);
        SnackDispenseHandler handler = new SnackDispenseHandler(coke);

        assertTrue(handler.dispenseSnack("Coke", 100));
        assertEquals(4, coke.getQuantity());
    }

    @Test
    void testNextHandler() {
        Snack coke = new Snack("Coke", 100, 5);
        Snack pepsi = new Snack("Pepsi", 100, 5);

        SnackDispenseHandler first = new SnackDispenseHandler(coke);
        SnackDispenseHandler second = new SnackDispenseHandler(pepsi);

        first.setNext(second);

        assertTrue(first.dispenseSnack("Pepsi", 100));
        assertEquals(5, coke.getQuantity());
        assertEquals(4, pepsi.getQuantity());
    }

    @Test
    void testInsufficientMoney() {
        Snack coke = new Snack("Coke", 100, 5);
        SnackDispenseHandler handler = new SnackDispenseHandler(coke);

        assertFalse(handler.dispenseSnack("Coke", 50));
        assertEquals(5, coke.getQuantity());
    }

    @Test
    void testSoldOut() {
        Snack snickers = new Snack("Snickers", 125, 0);
        SnackDispenseHandler handler = new SnackDispenseHandler(snickers);

        assertFalse(handler.dispenseSnack("Snickers", 125));
        assertEquals(0, snickers.getQuantity());
    }

    @Test
    void testUnknownSnack() {
        Snack coke = new Snack("Coke", 100, 5);
        SnackDispenseHandler handler = new SnackDispenseHandler(coke);

        assertFalse(handler.dispenseSnack("Unknown", 100));
    }
}
