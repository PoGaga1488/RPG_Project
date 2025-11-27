import java.util.Random;

public abstract class Character implements Attackable {
    protected String name;
    protected int level;
    protected int health;
    protected int maxHealth;

    protected Skill skill;
    public Inventory inventory = new Inventory();

    protected int exp = 0;
    protected int bonusDmg = 0;

    private Random rand = new Random();

    public Character(String name, int level, int health) {
        this.name = name;
        this.level = level;
        this.health = health;
        this.maxHealth = health;
    }

    public String getName() { return name; }
    public int getLevel() { return level; }
    public int getHealth() { return health; }
    public int getBonusDmg() { return bonusDmg; }

    public void takeDamage(int dmg) {
        this.health -= dmg;
        if (health < 0) health = 0;
    }

    public int randomDamage(int dmg) {
        return dmg / 2 + rand.nextInt(5);
    }

    public boolean canUseSkill() {
        return skill != null && skill.canUse();
    }

    public void useSkill(Character target) {
        skill.use(this, target);
        skill.resetCooldown();
    }

    public void skillTick() {
        if (skill != null) skill.tick();
    }

    public void fullHeal() {
        this.health = maxHealth;
    }

    public void addExp(int amount) {
        exp += amount;
        while (exp >= 100) {
            exp -= 100;
            level++;
            maxHealth += 10;
            health = maxHealth;
            System.out.println(name + " awansował na poziom " + level);
        }
    }

    public void addBonusDmg(int value) {
        bonusDmg += value;
    }
}
