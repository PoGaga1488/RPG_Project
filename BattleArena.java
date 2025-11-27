
public class BattleArena {
    public static void duel(Character c1, Character c2) {
        System.out.println("=== Pojedynek ===");
        c1.attack(c2);
        c2.attack(c1);
        System.out.println(c1.getName() + ": " + c1.getHealth());
        System.out.println(c2.getName() + ": " + c2.getHealth());
    }
}
