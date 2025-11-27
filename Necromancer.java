public class Necromancer extends Character {
    public Necromancer(String name, int level, int health) {
        super(name, level, health);
    }

    @Override
    public void attack(Character target) {
        int dmg = randomDamage(level * 5 + getBonusDmg());
        if (dmg < 0) dmg = 0;
        System.out.println(name + " rzuca zaklęcie ciemności za " + dmg);
        target.takeDamage(dmg);
    }
}
