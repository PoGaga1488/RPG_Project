public class MageSkill extends Skill {
    public MageSkill() {
        super("Triple Shot", 3);
    }

    @Override
    public void use(Character user, Character target) {
        int total = 0;
        for (int i = 0; i < 3; i++) {
            total += user.randomDamage(user.getLevel() * 2 + user.getBonusDmg());
        }
        System.out.println(user.getName() + " używa fierball " + total);
        target.takeDamage(total);
    }
}
