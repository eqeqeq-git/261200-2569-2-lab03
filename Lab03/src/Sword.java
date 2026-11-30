public class Sword {
    private final double baseDamage;
    private int level;

    public Sword(double baseDamage) { this(baseDamage, 0); }

    public Sword(double baseDamage, int level) {
        if (baseDamage < 0 || level < 0)
            throw new IllegalArgumentException("negative value");
        this.baseDamage = baseDamage;
        this.level = level;
    }

    public Sword(Sword other) { this(other.baseDamage, other.level); }

    public int level() { return level; }

    public void levelUp() { level++; }

    public double damage() { return baseDamage * (1 + 0.1 * level); }

    public double runSpeedDecrease(double r) { return r * (0.1 + 0.04 * level); }
}