public abstract class Skill {
    protected String name;
    protected int cooldown;
    protected int currentCooldown = 0;

    public Skill(String name, int cooldown) {
        this.name = name;
        this.cooldown = cooldown;
    }

    public boolean canUse() {
        return currentCooldown == 0;
    }

    public void resetCooldown() {
        currentCooldown = cooldown;
    }

    public void tick() {
        if (currentCooldown > 0) currentCooldown--;
    }

    public abstract void use(Character user, Character target);
}
