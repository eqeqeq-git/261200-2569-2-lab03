public class Shield {
    private final double baseDefense;
    private int level;

    public Shield(double baseDefense) { this(baseDefense, 0); }

    public Shield(double baseDefense, int level) {
        if (baseDefense < 0 || level < 0)
            throw new IllegalArgumentException("negative value");
        this.baseDefense = baseDefense;
        this.level = level;
    }

    public Shield(Shield other) { this(other.baseDefense, other.level); }

    public int level() { return level; }

    public void levelUp() { level++; }

    public double defense() { return baseDefense * (1 + 0.05 * level); }

    public double runSpeedDecrease(double r) { return r * (0.1 + 0.08 * level); }
}