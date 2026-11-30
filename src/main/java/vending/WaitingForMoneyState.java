package vending;

public class WaitingForMoneyState implements StateOfVendingMachine {

    @Override
    public int insertMoney(VendingMachine machine, int money) {
        machine.addMoney(money);

        if (machine.getMoney() >= machine.getSelectedSnack().getPrice()) {
            machine.setState(new DispensingSnackState());
            return machine.dispenseSnack();
        }

        return 0;
    }
}
