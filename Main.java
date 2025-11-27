import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Wybierz swoją klasę:");
        System.out.println("1. Warrior");
        System.out.println("2. Mage");
        System.out.println("3. Archer");
        System.out.println("4. Paladin");
        System.out.println("5. Rogue");
        System.out.println("6. Necromancer");
        System.out.println("7. Healer");

        int choice = sc.nextInt();

        Character player;

        switch (choice) {
            case 1 -> player = new Warrior("Gracz", 1, 100);
            case 2 -> player = new Mage("Gracz", 1, 80);
            case 3 -> player = new Archer("Gracz", 1, 90);
            case 4 -> player = new Paladin("Gracz", 1, 110);
            case 5 -> player = new Rogue("Gracz", 1, 85);
            case 6 -> player = new Necromancer("Gracz", 1, 95);
            case 7 -> player = new Healer("Gracz", 1, 70);
            default -> player = new Warrior("Gracz", 1, 100);
        }

        Random rand = new Random();

        while (true) {
            System.out.println("\n1. Walcz");
            System.out.println("2. Ekwipunek");
            System.out.println("3. Wyjdz");

            int x = sc.nextInt();
            if (x == 3) break;
            if (x == 2) {
                player.inventory.showItems();
                continue;
            }

            Character enemy = EnemyFactory.createRandomEnemy(player.getLevel());
            System.out.println("Pojawia się wróg: " + enemy.getName());

            while (player.getHealth() > 0 && enemy.getHealth() > 0) {
                System.out.println("\nTwoje HP: " + player.getHealth());
                System.out.println("HP wroga: " + enemy.getHealth());

                System.out.println("1. Atak");
                System.out.println("2. Blokuj (50%)");
                System.out.println("3. Użyj umiejętności");

                int action = sc.nextInt();

                if (action == 1) {
                    player.attack(enemy);
                }
                else if (action == 2) {
                    if (rand.nextInt(100) < 50) {
                        System.out.println("Blok udany! Kontratakujesz!");
                        player.attack(enemy);
                        continue;
                    } else {
                        System.out.println("Blok nieudany!");
                    }
                }
                else if (action == 3) {
                    if (player.canUseSkill()) {
                        player.useSkill(enemy);
                    } else {
                        System.out.println("Umiejętność na cooldownie!");
                        continue;
                    }
                }

                if (enemy.getHealth() <= 0) break;

                enemy.attack(player);

                player.skillTick();
            }

            if (player.getHealth() > 0) {
                System.out.println("\nPokonałeś wroga!");

                int gainedExp = rand.nextInt(20) + 10;
                System.out.println("Zdobyto exp: " + gainedExp);
                player.addExp(gainedExp);

                Item drop = ItemFactory.randomItem();
                System.out.println("Zdobyto przedmiot: " + drop.getName());
                player.inventory.addItem(drop);
            } else {
                System.out.println("Przegrałeś!");
                break;
            }

            player.fullHeal();
        }
    }
}
