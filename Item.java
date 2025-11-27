public class Item {
    private String name;
    private int dmgBonus;
    private int hpBonus;

    public Item(String name, int dmgBonus, int hpBonus) {
        this.name = name;
        this.dmgBonus = dmgBonus;
        this.hpBonus = hpBonus;
    }

    public String getName() { return name; }
    public int getDmgBonus() { return dmgBonus; }
    public int getHpBonus() { return hpBonus; }
}
