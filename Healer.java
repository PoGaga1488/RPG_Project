public class Healer extends Character {
    public Healer(String name, int level, int health) {
        super(name, level, health);
    }

    @Override
    public void attack(Character target) {
        int heal = level * 3;
        System.out.println(name + " leczy " + target.getName() + " o " + heal);
        target.takeDamage(-heal);
    }
}
