
import java.util.Scanner;
import java.util.Random;

public class SnakeAndLadder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int player1 = 0;
        int player2 = 0;

        int turn = 1;

        while (player1 < 100 && player2 < 100) {

            System.out.println("\nPlayer " + turn + " Turn");

            System.out.println("Press 1 to roll the dice");
            sc.nextInt();

            int dice = random.nextInt(6) + 1;

            System.out.println("Dice Number: " + dice);

            int position;

            if (turn == 1) {
                position = player1;
            } else {
                position = player2;
            }

            if (position + dice <= 100) {

                position = position + dice;

                System.out.println("New Position: " + position);

                switch (position) {

                    case 4:
                        position = 25;
                        System.out.println("You got a Ladder!");
                        break;

                    case 13:
                        position = 46;
                        System.out.println("You got a Ladder!");
                        break;

                    case 33:
                        position = 49;
                        System.out.println("You got a Ladder!");
                        break;

                    case 42:
                        position = 63;
                        System.out.println("Ladder!");
                        break;

                    case 50:
                        position = 69;
                        System.out.println("Ladder!");
                        break;

                    case 62:
                        position = 81;
                        System.out.println("Ladder!");
                        break;

                    case 74:
                        position = 92;
                        System.out.println("Ladder!");
                        break;

                    case 27:
                        position = 5;
                        System.out.println("Snake");
                        break;

                    case 40:
                        position = 3;
                        System.out.println("Snake");
                        break;

                    case 54:
                        position = 31;
                        System.out.println("Snake");
                        break;

                    case 66:
                        position = 45;
                        System.out.println("Snake");
                        break;

                    case 76:
                        position = 58;
                        System.out.println("Snake");
                        break;

                    case 89:
                        position = 53;
                        System.out.println("Snake");
                        break;

                    case 99:
                        position = 41;
                        System.out.println("Snake");
                        break;
                }
            }

            if (turn == 1) {

                player1 = position;

                System.out.println("Player 1 Position: " + player1);

            } else {

                player2 = position;

                System.out.println("Player 2 Position: " + player2);
            }

            if (player1 == 100) {

                System.out.println("\nPlayer 1 Wins!");

            } else if (player2 == 100) {

                System.out.println("\nPlayer 2 Wins!");

            }

            if (turn == 1) {
                turn = 2;
            } else {
                turn = 1;
            }
        }


    }
}
