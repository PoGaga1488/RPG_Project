public class ArcherSkill extends Skill {
    public ArcherSkill() {
        super("Triple Shot", 3);
    }

    @Override
    public void use(Character user, Character target) {
        int total = 0;
        for (int i = 0; i < 3; i++) {
            total += user.randomDamage(user.getLevel() * 2 + user.getBonusDmg());
        }
        System.out.println(user.getName() + " używa Triple Shot za " + total);
        target.takeDamage(total);
    }
}
