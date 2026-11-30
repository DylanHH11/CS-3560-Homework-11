package vending;

public class IdleState implements StateOfVendingMachine {

    @Override
    public boolean selectSnack(VendingMachine machine, String name) {
        Snack snack = machine.findSnack(name);

        if (snack == null) {
            return false;
        }

        machine.setSelectedSnack(snack);
        machine.setState(new WaitingForMoneyState());

        return true;
    }
}
