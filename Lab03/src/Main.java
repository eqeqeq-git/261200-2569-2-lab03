public class Main {
    public static void main(String[] args) {
        Character hero = new Character(5, 10);
        System.out.println("maxHP=" + hero.maxHp() + " maxMana=" + hero.maxMana());
        System.out.println("speed=" + hero.runSpeed());

        Sword sw = new Sword(30);
        hero.equipSword(sw);
        sw.levelUp();
        System.out.println(hero.sword().level());
        System.out.println("speed=" + hero.runSpeed());
        hero.levelUpSword();
        System.out.println(hero.sword().level());
        System.out.println("speed=" + hero.runSpeed());

        Character eq = new Character(3, 10);
        eq.equipShield(new Shield(10));
        System.out.println("eq took " + eq.takeAttack(hero.sword()));
        System.out.println("eq hp=" + eq.hp());
    }
}