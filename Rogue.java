public class Rogue extends Character {
    public Rogue(String name, int level, int health) {
        super(name, level, health);
    }

    @Override
    public void attack(Character target) {
        int dmg = randomDamage(level * 2 + 10 + getBonusDmg());
        if (dmg < 0) dmg = 0;
        System.out.println(name + " wykonuje cios w plecy za " + dmg);
        target.takeDamage(dmg);
    }
}
