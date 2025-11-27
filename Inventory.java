import java.util.ArrayList;

public class Inventory {
    private ArrayList<Item> items = new ArrayList<>();

    public void addItem(Item it) {
        for (Item existing : items) {
            if (existing.getName().equals(it.getName())) {
                System.out.println("Przedmiot już posiadasz – brak efektu.");
                return;
            }
        }
        items.add(it);
    }

    public int getTotalDamageBonus() {
        int sum = 0;
        for (Item it : items) sum += it.getDmgBonus();
        return sum;
    }

    public int getTotalHpBonus() {
        int sum = 0;
        for (Item it : items) sum += it.getHpBonus();
        return sum;
    }

    public void showItems() {
        if (items.isEmpty()) {
            System.out.println("Brak przedmiotów");
            return;
        }
        for (Item it : items) System.out.println(it.getName());
    }
}
