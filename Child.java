package app.model.children;

import app.model.gifts.Gift;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a child in Santa's list with full encapsulation.
 * Two children are considered equal if they have the same name.
 */
public class Child {
    private String name;
    private int age;
    private boolean isNice;
    private final List<Gift> wishlist;

    /**
     * Creates a new Child with validation.
     * 
     * @param name the child's name (cannot be null or empty)
     * @param age the child's age (must be >= 0)
     * @throws IllegalArgumentException if validation fails
     */
    public Child(String name, int age) {
        this(name, age, true);
    }

    /**
     * Creates a new Child with validation.
     * 
     * @param name the child's name (cannot be null or empty)
     * @param age the child's age (must be >= 0)
     * @param isNice whether the child is on the nice list
     * @throws IllegalArgumentException if validation fails
     */
    public Child(String name, int age, boolean isNice) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (age < 0) {
            throw new IllegalArgumentException("Age must be >= 0, but was: " + age);
        }
        this.name = name.trim();
        this.age = age;
        this.isNice = isNice;
        this.wishlist = new ArrayList<>();
    }

    // Getters with full encapsulation
    
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean isNice() {
        return isNice;
    }

    /**
     * Returns a defensive copy of the wishlist to prevent external modification.
     * 
     * @return a new list containing the child's wishes
     */
    public List<Gift> getWishlist() {
        return new ArrayList<>(wishlist);
    }

    // Setters with validation
    
    /**
     * Sets the child's name with validation.
     * 
     * @param name the new name (cannot be null or empty)
     * @throws IllegalArgumentException if name is invalid
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name.trim();
    }

    /**
     * Sets the child's age with validation.
     * 
     * @param age the new age (must be >= 0)
     * @throws IllegalArgumentException if age is negative
     */
    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age must be >= 0, but was: " + age);
        }
        this.age = age;
    }

    public void setNice(boolean nice) {
        isNice = nice;
    }

    // Wishlist management methods
    
    /**
     * Adds a gift to the child's wishlist.
     * 
     * @param gift the gift to add (cannot be null)
     * @throws IllegalArgumentException if gift is null
     */
    public void addToWishlist(Gift gift) {
        if (gift == null) {
            throw new IllegalArgumentException("Gift cannot be null");
        }
        wishlist.add(gift);
    }

    /**
     * Removes a gift from the child's wishlist.
     * 
     * @param gift the gift to remove
     * @return true if the gift was removed, false otherwise
     */
    public boolean removeFromWishlist(Gift gift) {
        return wishlist.remove(gift);
    }

    /**
     * Clears all gifts from the wishlist.
     */
    public void clearWishlist() {
        wishlist.clear();
    }

    /**
     * Returns the number of gifts in the wishlist.
     * 
     * @return the wishlist size
     */
    public int getWishlistSize() {
        return wishlist.size();
    }

    // Object contract methods
    
    /**
     * Two children are equal if they have the same name.
     * This represents identity based on name, allowing multiple registry
     * calls for the same child instance.
     * 
     * @param o the object to compare
     * @return true if the names are equal (case-insensitive)
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Child child = (Child) o;
        return name.equalsIgnoreCase(child.name);
    }

    /**
     * Hash code based on name (consistent with equals).
     * 
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase());
    }

    /**
     * Returns a string representation for UI debugging.
     * 
     * @return formatted string with child details
     */
    @Override
    public String toString() {
        return "Child{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", isNice=" + isNice +
                ", wishlistSize=" + wishlist.size() +
                '}';
    }
}
