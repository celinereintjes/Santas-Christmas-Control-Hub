package app.model.gifts;

/**
 * Represents a toy gift
 */
public class Toy extends Gift {
    private String ageRange;
    private String category;

    public Toy(String name, double price, String ageRange, String category) {
        super(name, price);
        this.ageRange = ageRange;
        this.category = category;
    }

    public String getAgeRange() {
        return ageRange;
    }

    public void setAgeRange(String ageRange) {
        this.ageRange = ageRange;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String getDescription() {
        return "Toy: " + getName() + " (Age: " + ageRange + ", Category: " + category + ")";
    }
    
    @Override
    public int happinessScore() {
        return 10; // Base happiness score for toys
    }
}
