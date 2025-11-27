import java.util.Random;

public class ItemFactory {
    static Random r = new Random();

    public static Item randomItem() {
        int type = r.nextInt(4);

        return switch (type) {
            case 0 -> new Item("Miecz +3 dmg", 3, 0);
            case 1 -> new Item("Pierścień życia +5 HP", 0, 5);
            case 2 -> new Item("Amulet mocy +2 dmg", 2, 0);
            default -> new Item("Zbroja +10 HP", 0, 10);
        };
    }
}
