public class Mage extends Character {
    public Mage(String name, int level, int health) {
        super(name, level, health);
        this.skill = new MageSkill();
    }

    @Override
    public void attack(Character target) {
        int dmg = randomDamage(level * 4 + bonusDmg);
        System.out.println(name + " rzuca fireball za " + dmg);
        target.takeDamage(dmg);
    }
}
