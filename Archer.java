public class Archer extends Character {
    public Archer(String name, int level, int health) {
        super(name, level, health);
        this.skill = new ArcherSkill();
    }

    @Override
    public void attack(Character target) {
        int dmg = randomDamage(level * 2 + bonusDmg);
        System.out.println(name + " strzela z łuku za " + dmg);
        target.takeDamage(dmg);
    }
}
