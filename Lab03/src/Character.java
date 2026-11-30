public class Character {
    private int level;
    private double hp, mana;
    private final double baseRunSpeed;
    private Sword sword;
    private Shield shield;

    public Character(int level, double baseRunSpeed) {
        if (level < 0 || baseRunSpeed < 0)
            throw new IllegalArgumentException("negative value");
        this.level = level;
        this.baseRunSpeed = baseRunSpeed;
        this.hp = maxHp();
        this.mana = maxMana();
    }

    public int level() { return level; }

    public void levelUp() { level++; }

    public double maxHp()   { return 100 + 10 * level; }
    public double maxMana() { return 50 + 2 * level; }
    public double hp()      { return hp; }
    public double mana()    { return mana; }
    public boolean isAlive() { return hp > 0; }


    public void equipSword(Sword s) { sword = new Sword(s); }
    public void unequipSword()      { sword = null; }
    public boolean hasSword()       { return sword != null; }
    public void levelUpSword()      { if (sword != null) sword.levelUp(); }
    public Sword sword()            { return sword == null ? null : new Sword(sword); }

    public void equipShield(Shield s) { shield = new Shield(s); }
    public void unequipShield()       { shield = null; }
    public boolean hasShield()        { return shield != null; }
    public void levelUpShield()       { if (shield != null) shield.levelUp(); }
    public Shield shield()            { return shield == null ? null : new Shield(shield); }

    public double attackDamage() { return sword == null ? 0 : sword.damage(); }

    public double takeAttack(Sword attacker) {
        double dmg = attacker.damage();
        if (shield != null) dmg -= shield.defense();
        dmg = Math.max(0, dmg);
        hp = Math.max(0, hp - dmg);
        return dmg;
    }

    public double runSpeed() {
        double v = baseRunSpeed * (0.1 + 0.03 * level);
        if (sword != null)  v -= sword.runSpeedDecrease(baseRunSpeed);
        if (shield != null) v -= shield.runSpeedDecrease(baseRunSpeed);
        return Math.max(0, v);
    }
}