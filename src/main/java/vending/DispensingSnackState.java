package vending;

public class DispensingSnackState implements StateOfVendingMachine {

    @Override
    public int dispenseSnack(VendingMachine machine) {
        Snack snack = machine.getSelectedSnack();
        int paid = machine.getMoney();

        if (snack == null || paid < snack.getPrice()) {
            return 0;
        }

        int returnedMoney;

        if (machine.dispenseSelectedSnack()) {
            returnedMoney = paid - snack.getPrice();
        } else {
            returnedMoney = paid;
        }

        machine.reset();

        return returnedMoney;
    }
}
