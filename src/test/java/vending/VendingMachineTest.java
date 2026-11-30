package vending;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class VendingMachineTest {

    @Test
    void testInitialState() {
        VendingMachine machine = new VendingMachine(List.of());

        assertInstanceOf(IdleState.class, machine.getState());
        assertEquals(0, machine.getMoney());
        assertNull(machine.getSelectedSnack());
    }

    @Test
    void testSelectSnack() {
        Snack coke = new Snack("Coke", 100, 5);
        VendingMachine machine = new VendingMachine(List.of(coke));

        assertFalse(machine.selectSnack("Unknown"));
        assertInstanceOf(IdleState.class, machine.getState());

        assertTrue(machine.selectSnack("Coke"));
        assertSame(coke, machine.getSelectedSnack());
        assertInstanceOf(WaitingForMoneyState.class, machine.getState());
    }

    @Test
    void testInsertMoney() {
        Snack coke = new Snack("Coke", 100, 5);
        VendingMachine machine = new VendingMachine(List.of(coke));

        machine.selectSnack("Coke");
        machine.insertMoney(50);

        assertEquals(50, machine.getMoney());
        assertEquals(5, coke.getQuantity());
        assertInstanceOf(WaitingForMoneyState.class, machine.getState());

        assertEquals(0, machine.insertMoney(50));

        assertEquals(4, coke.getQuantity());
        assertEquals(0, machine.getMoney());
        assertNull(machine.getSelectedSnack());
        assertInstanceOf(IdleState.class, machine.getState());
    }

    @Test
    void testChange() {
        Snack coke = new Snack("Coke", 100, 5);
        VendingMachine machine = new VendingMachine(List.of(coke));

        machine.selectSnack("Coke");

        assertEquals(50, machine.insertMoney(150));
        assertEquals(4, coke.getQuantity());
    }

    @Test
    void testSoldOutAndRefund() {
        Snack snickers = new Snack("Snickers", 125, 1);
        VendingMachine machine = new VendingMachine(List.of(snickers));

        machine.selectSnack("Snickers");
        machine.insertMoney(125);

        assertEquals(0, snickers.getQuantity());

        machine.selectSnack("Snickers");

        assertEquals(150, machine.insertMoney(150));
        assertEquals(0, snickers.getQuantity());
        assertEquals(0, machine.getMoney());
        assertInstanceOf(IdleState.class, machine.getState());
    }

    @Test
    void testMoneyWithoutSelection() {
        VendingMachine machine = new VendingMachine(List.of());

        assertEquals(100, machine.insertMoney(100));
        assertEquals(0, machine.getMoney());
        assertEquals(0, machine.dispenseSnack());
        assertInstanceOf(IdleState.class, machine.getState());
    }

    @Test
    void testActionsWhileWaiting() {
        Snack coke = new Snack("Coke", 100, 5);
        Snack pepsi = new Snack("Pepsi", 100, 5);

        VendingMachine machine = new VendingMachine(List.of(coke, pepsi));

        machine.selectSnack("Coke");
        machine.insertMoney(50);

        assertFalse(machine.selectSnack("Pepsi"));
        assertSame(coke, machine.getSelectedSnack());
        assertEquals(0, machine.dispenseSnack());
        assertEquals(5, coke.getQuantity());
        assertEquals(50, machine.getMoney());
    }

    @Test
    void testInvalidMoney() {
        VendingMachine machine = new VendingMachine(List.of());

        assertThrows(IllegalArgumentException.class,
                () -> machine.insertMoney(-100));

        assertThrows(IllegalArgumentException.class,
                () -> machine.insertMoney(0));
    }
}
