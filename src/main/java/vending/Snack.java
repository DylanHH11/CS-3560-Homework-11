package vending;

public class Snack {

    private final String name;
    private final int price;
    private int quantity;

    public Snack(String name, int price, int quantity) {
        if (price <= 0 || quantity < 0) {
            throw new IllegalArgumentException("Invalid snack");
        }

        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean dispense() {
        if (quantity == 0) {
            return false;
        }

        quantity--;
        return true;
    }
}
