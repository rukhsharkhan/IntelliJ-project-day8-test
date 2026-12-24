import java.util.Arrays;

public class PartA {
    static double calculateBill(int u) {
        double bill = 0;
        if (u > 400) {
            bill += (u - 400) * 6.00;
            u = 400;
        }
        if (u > 200) {
            bill += (u - 200) * 4.50;
            u = 200;
        }
        if (u > 100) {
            bill += (u - 100) * 2.25;
        }
        return bill;
    }
    public static void main(String[] args) {

        int[] readings = {80, 150, 350, 500, -20};
        for (int u : readings) {
            if (u < 0) {
                System.out.println(u + " units -> Invalid reading");
            } else {
                System.out.println(u + " units -> Rs " + calculateBill(u));
            }
        }
        int[] marks = {72, 45, 91, 60, 88, 35, 77};
        int highest = marks[0];
        int lowest = marks[0];
        int sum = 0;
        for (int m : marks) {
            if (m > highest) highest = m;
            if (m < lowest) lowest = m;
            sum += m;
        }
        double avg = (double) sum / marks.length;
        int above = 0;
        int second = Integer.MIN_VALUE;
        for (int m : marks) {
            if (m > avg) above++;
            if (m < highest && m > second) second = m;
        }

        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);
        System.out.printf("Average: %.2f%n", avg);
        System.out.println("Above average: " + above);
        System.out.println("Second highest: " + second);

        for (int i = 0, j = marks.length - 1; i < j; i++, j--) {
            int temp = marks[i];
            marks[i] = marks[j];
            marks[j] = temp;
        }
        System.out.println("Reversed " + Arrays.toString(marks));
    }
}
