package vending;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class VendingDriverTest {

    @Test
    void testDriver() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;

        try {
            System.setOut(new PrintStream(output));
            VendingDriver.main(new String[0]);
        } finally {
            System.setOut(original);
        }

        assertTrue(output.toString().contains("Snickers quantity: 0"));
        assertTrue(output.toString().contains("Refund: 150"));
        assertTrue(output.toString().contains("Final state: IdleState"));
    }
}
