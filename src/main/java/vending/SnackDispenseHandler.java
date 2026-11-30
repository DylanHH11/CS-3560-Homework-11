package vending;

public class SnackDispenseHandler {

    private final Snack snack;
    private SnackDispenseHandler next;

    public SnackDispenseHandler(Snack snack) {
        this.snack = snack;
    }

    public void setNext(SnackDispenseHandler next) {
        this.next = next;
    }

    public boolean dispenseSnack(String name, int money) {
        if (snack.getName().equals(name)) {
            if (money >= snack.getPrice()) {
                return snack.dispense();
            }

            return false;
        }

        if (next != null) {
            return next.dispenseSnack(name, money);
        }

        return false;
    }
}
