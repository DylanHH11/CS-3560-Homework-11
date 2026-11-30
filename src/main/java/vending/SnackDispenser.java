package vending;

import java.util.List;

public class SnackDispenser {

    private SnackDispenseHandler first;

    public SnackDispenser(List<Snack> snacks) {
        SnackDispenseHandler previous = null;

        for (Snack snack : snacks) {
            SnackDispenseHandler handler = new SnackDispenseHandler(snack);

            if (first == null) {
                first = handler;
            } else {
                previous.setNext(handler);
            }

            previous = handler;
        }
    }

    public boolean dispenseSnack(String name, int money) {
        if (first == null) {
            return false;
        }

        return first.dispenseSnack(name, money);
    }
}
