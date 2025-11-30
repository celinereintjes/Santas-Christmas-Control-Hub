package app.model.gifts;

/**
 * Abstract base class for all gifts
 */
public abstract class Gift {
    private String name;
    private double price;

    public Gift(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public abstract String getDescription();
    
    public abstract int happinessScore();

    @Override
    public String toString() {
        return name + " ($" + price + ")";
    }
}
