public class WarriorSkill extends Skill {
    public WarriorSkill() {
        super("Power Strike", 3);
    }

    @Override
    public void use(Character user, Character target) {
        int dmg = user.randomDamage(user.getLevel() * 10 + user.getBonusDmg());
        System.out.println(user.getName() + " używa POWER STRIKE za " + dmg);
        target.takeDamage(dmg);
    }
}
