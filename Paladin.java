public class Paladin extends Character {
    public Paladin(String name, int level, int health) {
        super(name, level, health);
    }

    @Override
    public void attack(Character target) {
        int dmg = randomDamage(level * 3 + 5 + getBonusDmg());
        if (dmg < 0) dmg = 0;
        System.out.println(name + " atakuje świętym mieczem za " + dmg);
        target.takeDamage(dmg);
    }
}
