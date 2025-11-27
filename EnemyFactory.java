import java.util.Random;

public class EnemyFactory {
    static int fightCounter = 0;

    public static Character createRandomEnemy(int playerLevel) {
        fightCounter++;
        Random r = new Random();

        if (fightCounter % 5 == 0) {
            System.out.println("BOSS nadciąga!");
            return new Warrior("Smoczy Władca", playerLevel + 2, 200 + playerLevel * 20);
        }

        int type = r.nextInt(5);

        return switch (type) {
            case 0 -> new Warrior("Goblin Wojownik", playerLevel, 50 + playerLevel * 5);
            case 1 -> new Mage("Czarnoksiężnik", playerLevel, 40 + playerLevel * 4);
            case 2 -> new Rogue("Złodziej", playerLevel, 45 + playerLevel * 5);
            case 3 -> new Archer("Łucznik", playerLevel, 55 + playerLevel * 4);
            default -> new Necromancer("Upiorny Mag", playerLevel, 60 + playerLevel * 6);
        };
    }
}
