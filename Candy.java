package app.model.gifts;

/**
 * Represents a candy gift
 */
public class Candy extends Gift {
    private String flavor;
    private int quantity;

    public Candy(String name, double price, String flavor, int quantity) {
        super(name, price);
        this.flavor = flavor;
        this.quantity = quantity;
    }

    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String getDescription() {
        return "Candy: " + getName() + " (Flavor: " + flavor + ", Quantity: " + quantity + ")";
    }
    
    @Override
    public int happinessScore() {
        return 5; // Base happiness score for candy
    }
}
