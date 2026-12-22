
import java.util.Random;
public class SnakeLadder {
    public static void main(String[] args) {
        Random r = new Random();
        int pos = 0;
        int count = 0;
        System.out.println("Welcome to Snake and Ladder Game");
        while (pos < 100) {
            int dice = r.nextInt(6) + 1;
            int opt = r.nextInt(3);
            count++;
            System.out.println("\nDice: " + dice);
            if (opt == 0) {
                System.out.println("No Play");
            }
            else if (opt == 1) {
                if (pos + dice <= 100) {
                    pos = pos + dice;
                }
                System.out.println("Ladder");
            }
            else {
                pos = pos - dice;

                if (pos < 0) {
                    pos = 0;
                }

                System.out.println("Snake");
            }

            System.out.println("Position: " + pos);
        }

        System.out.println("\nYou Won!");
        System.out.println("Total Dice Rolls: " + count);
    }
}
