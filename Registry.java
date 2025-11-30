package app.model.gifts;

import java.util.ArrayList;
import java.util.List;

import app.model.children.Child;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Generic registry mapping Child -> List of gifts (T extends Gift).
 *
 * Methods are intentionally minimal and documented.
 */
public class Registry<T extends Gift> {
    private final Map<Child, List<T>> entries = new HashMap<>();

    /**
     * Add a gift for a child.
     */
    public synchronized void addGift(Child child, T gift) {
        Objects.requireNonNull(child);
        Objects.requireNonNull(gift);
        entries.computeIfAbsent(child, k -> new ArrayList<>()).add(gift);
    }

    /**
     * Get list of gifts for a child (never null, may be empty).
     * Returns an unmodifiable copy to protect internal state.
     */
    public List<T> getGifts(Child child) {
        List<T> list = entries.get(child);
        if (list == null) return Collections.emptyList();
        return Collections.unmodifiableList(new ArrayList<>(list));
    }

    /**
     * Compute total happiness for the given child using streams.
     */
    public int totalHappiness(Child child) {
        return getGifts(child).stream()
                .mapToInt(Gift::happinessScore)
                .sum();
    }

    /**
     * Return children sorted by descending total happiness.
     */
    public List<Child> getChildrenSortedByHappiness() {
        return entries.keySet().stream()
                .sorted(Comparator.comparingInt(this::totalHappiness).reversed())
                .collect(Collectors.toList());
    }

    /**
     * All children currently registered.
     */
    public Set<Child> getChildren() {
        return Collections.unmodifiableSet(entries.keySet());
    }

    /**
     * Returns the total number of gifts across all children.
     */
    public int getTotalGifts() {
        return entries.values().stream()
                .mapToInt(List::size)
                .sum();
    }
}