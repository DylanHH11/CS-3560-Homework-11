package vending;

import java.util.List;

public class VendingMachine {

    private final List<Snack> snacks;
    private final SnackDispenser dispenser;

    private StateOfVendingMachine state;
    private Snack selectedSnack;
    private int money;

    public VendingMachine(List<Snack> snacks) {
        this.snacks = List.copyOf(snacks);
        this.dispenser = new SnackDispenser(this.snacks);
        this.state = new IdleState();
    }

    public boolean selectSnack(String name) {
        return state.selectSnack(this, name);
    }

    public int insertMoney(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        return state.insertMoney(this, amount);
    }

    public int dispenseSnack() {
        return state.dispenseSnack(this);
    }

    public StateOfVendingMachine getState() {
        return state;
    }

    public Snack getSelectedSnack() {
        return selectedSnack;
    }

    public int getMoney() {
        return money;
    }

    Snack findSnack(String name) {
        for (Snack snack : snacks) {
            if (snack.getName().equals(name)) {
                return snack;
            }
        }

        return null;
    }

    void setSelectedSnack(Snack snack) {
        selectedSnack = snack;
    }

    void setState(StateOfVendingMachine state) {
        this.state = state;
    }

    void addMoney(int amount) {
        money += amount;
    }

    boolean dispenseSelectedSnack() {
        return dispenser.dispenseSnack(selectedSnack.getName(), money);
    }

    void reset() {
        selectedSnack = null;
        money = 0;
        state = new IdleState();
    }
}
