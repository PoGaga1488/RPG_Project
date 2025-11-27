import java.util.Random;

public class Damage {
    private static Random r = new Random();

    public static int randomize(int base) {
        return base + r.nextInt(6) - 3;
    }
}
