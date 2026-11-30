package vending;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SnackDispenserTest {

    @Test
    void testDispenseFromChain() {
        Snack coke = new Snack("Coke", 100, 5);
        Snack pepsi = new Snack("Pepsi", 100, 5);
        Snack cheetos = new Snack("Cheetos", 150, 5);
        Snack doritos = new Snack("Doritos", 150, 5);
        Snack kitkat = new Snack("KitKat", 125, 5);
        Snack snickers = new Snack("Snickers", 125, 1);

        SnackDispenser dispenser = new SnackDispenser(
                List.of(coke, pepsi, cheetos, doritos, kitkat, snickers));

        assertTrue(dispenser.dispenseSnack("Snickers", 125));
        assertEquals(0, snickers.getQuantity());
        assertEquals(5, coke.getQuantity());
        assertEquals(5, pepsi.getQuantity());
        assertEquals(5, cheetos.getQuantity());
        assertEquals(5, doritos.getQuantity());
        assertEquals(5, kitkat.getQuantity());
    }

    @Test
    void testEmptyDispenser() {
        SnackDispenser dispenser = new SnackDispenser(List.of());

        assertFalse(dispenser.dispenseSnack("Coke", 100));
    }
}
