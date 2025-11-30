package app.model.trees;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TreeController {
    private final History history = new History();

    // private inner class storing generated trees
    private class History {
        private final List<String> trees = new ArrayList<>();
        void addTree(String t) { trees.add(t); }
        List<String> getAll() { return new ArrayList<>(trees); }
    }

    /**
     * Generate a tree of height h and store it in history.
     * Throws InvalidHeightException to the caller.
     */
    public String generateTree(int h) throws InvalidHeightException {
        ChristmasTree t = new ChristmasTree(h);
        String ascii = t.build();
        history.addTree(ascii);
        return ascii;
    }

    /**
     * Return previously generated trees whose height is >= minHeight.
     * Since history stores ascii only, we infer height by counting lines (minus trunk).
     */
    public List<String> previousTreesAtLeastHeight(int minHeight) {
        return history.getAll().stream()
                .filter(s -> {
                    int lines = (int) s.lines().count(); // includes trunk
                    return (lines - 1) >= minHeight; // subtract trunk line
                })
                .collect(Collectors.toList());
    }

    public List<String> getAllHistory() {
        return history.getAll();
    }
}
