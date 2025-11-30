package app.model.trees;

public class ChristmasTree {
    private final int height;

    public ChristmasTree(int height) throws InvalidHeightException {
        if (height < 1) throw new InvalidHeightException("Height must be >= 1");
        this.height = height;
    }

    public int getHeight() { return height; }

    /**
     * Build the full ASCII tree.
     */
    public String build() {
        StringBuilder sb = new StringBuilder();
        buildLevel(sb, 1);
        // trunk
        int trunkPadding = height - 1;
        sb.append(" ".repeat(trunkPadding)).append("|").append(System.lineSeparator());
        return sb.toString();
    }

    // private recursive helper: add level 'level' then recurse
    private void buildLevel(StringBuilder sb, int level) {
        if (level > height) return;
        int spaces = height - level;
        int stars = 2 * level - 1;
        sb.append(" ".repeat(spaces)).append("*".repeat(stars)).append(System.lineSeparator());
        buildLevel(sb, level + 1);
    }
}