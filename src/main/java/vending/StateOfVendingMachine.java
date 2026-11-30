package vending;

public interface StateOfVendingMachine {

    default boolean selectSnack(VendingMachine machine, String name) {
        return false;
    }

    default int insertMoney(VendingMachine machine, int money) {
        return money;
    }

    default int dispenseSnack(VendingMachine machine) {
        return 0;
    }
}
