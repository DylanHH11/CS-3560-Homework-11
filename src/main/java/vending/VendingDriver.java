package vending;

import java.util.List;

public class VendingDriver {

    public static void main(String[] args) {
        Snack coke = new Snack("Coke", 100, 5);
        Snack pepsi = new Snack("Pepsi", 100, 5);
        Snack cheetos = new Snack("Cheetos", 150, 5);
        Snack doritos = new Snack("Doritos", 150, 5);
        Snack kitkat = new Snack("KitKat", 125, 5);
        Snack snickers = new Snack("Snickers", 125, 1);

        VendingMachine machine = new VendingMachine(
                List.of(coke, pepsi, cheetos, doritos, kitkat, snickers));

        System.out.println("Starting state: "
                + machine.getState().getClass().getSimpleName());

        System.out.println("\nSelecting Coke");
        machine.selectSnack("Coke");

        System.out.println("Current state: "
                + machine.getState().getClass().getSimpleName());

        machine.insertMoney(50);
        System.out.println("Money inserted: " + machine.getMoney());
        System.out.println("Coke quantity: " + coke.getQuantity());

        int change = machine.insertMoney(75);
        System.out.println("Change: " + change);
        System.out.println("Coke quantity: " + coke.getQuantity());

        for (Snack snack : List.of(pepsi, cheetos, doritos, kitkat)) {
            System.out.println("\nSelecting " + snack.getName());

            machine.selectSnack(snack.getName());
            change = machine.insertMoney(snack.getPrice());

            System.out.println("Change: " + change);
            System.out.println("Quantity: " + snack.getQuantity());
        }

        System.out.println("\nSelecting Snickers");
        machine.selectSnack("Snickers");
        machine.insertMoney(125);

        System.out.println("Snickers quantity: " + snickers.getQuantity());

        System.out.println("\nSelecting Snickers again");
        machine.selectSnack("Snickers");

        int refund = machine.insertMoney(150);

        System.out.println("Snickers quantity: " + snickers.getQuantity());
        System.out.println("Refund: " + refund);

        System.out.println("Final state: "
                + machine.getState().getClass().getSimpleName());
    }
}
