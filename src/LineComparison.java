
import java.util.Scanner;

class Line {
    int x1, y1, x2, y2;

    Line(int x1, int y1, int x2, int y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }
    double len() {
        return Math.sqrt((x2-x1)*(x2-x1) + (y2-y1)*(y2-y1));
    }
}

public class LineComparison {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first line coordinates:");
        System.out.print("Enter x1: ");
        int x1 = sc.nextInt();
        System.out.print("Enter y1: ");
        int y1 = sc.nextInt();
        System.out.print("Enter x2: ");
        int x2 = sc.nextInt();
        System.out.print("Enter y2: ");
        int y2 = sc.nextInt();
        Line l1 = new Line(x1, y1, x2, y2);
        System.out.println("Enter second line coordinates:");
        System.out.print("x1: ");
        x1 = sc.nextInt();
        System.out.print("y1: ");
        y1 = sc.nextInt();
        System.out.print("x2: ");
        x2 = sc.nextInt();
        System.out.print("y2: ");
        y2 = sc.nextInt();
        Line l2 = new Line(x1, y1, x2, y2);
        double a = l1.len();
        double b = l2.len();
        System.out.println("First Line Length: " + a);
        System.out.println("Second Line Length: " + b);
        if (a == b) {
            System.out.println("Both lines are equal");
        } else {
            System.out.println("Both lines are not equal");
        }
        if (a > b) {
            System.out.println("First line is greater");
        } else if (a < b) {
            System.out.println("Second line is greater");
        } else {
            System.out.println("Both lines have same length");
        }
    }
}
