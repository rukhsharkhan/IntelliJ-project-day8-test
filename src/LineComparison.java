
import java.util.Scanner;

class Line implements Comparable<Line> {

    int x1, y1, x2, y2;

    Line(int x1, int y1, int x2, int y2) {

        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    public double calculateLength() {

        double length = Math.sqrt(
                Math.pow(x2 - x1, 2) +
                        Math.pow(y2 - y1, 2)
        );

        return length;
    }

    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || !(obj instanceof Line)) {
            return false;
        }

        Line line = (Line) obj;

        return x1 == line.x1 &&
                y1 == line.y1 &&
                x2 == line.x2 &&
                y2 == line.y2;
    }

    public int compareTo(Line line) {

        return Double.compare(
                this.calculateLength(),
                line.calculateLength()
        );
    }
}

public class LineComparison {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Line Comparison Program");

        System.out.println("Enter first line coordinates:");

        System.out.print("Enter x1: ");
        int x1 = sc.nextInt();

        System.out.print("Enter y1: ");
        int y1 = sc.nextInt();

        System.out.print("Enter x2: ");
        int x2 = sc.nextInt();

        System.out.print("Enter y2: ");
        int y2 = sc.nextInt();

        Line line1 = new Line(x1, y1, x2, y2);

        System.out.println("Enter second line coordinates:");

        System.out.print("Enter x1: ");
        int x3 = sc.nextInt();

        System.out.print("Enter y1: ");
        int y3 = sc.nextInt();

        System.out.print("Enter x2: ");
        int x4 = sc.nextInt();

        System.out.print("Enter y2: ");
        int y4 = sc.nextInt();

        Line line2 = new Line(x3, y3, x4, y4);

        double length1 = line1.calculateLength();
        double length2 = line2.calculateLength();

        System.out.println("Length of first line: " + length1);
        System.out.println("Length of second line: " + length2);

        if (line1.equals(line2)) {

            System.out.println("Both lines are equal");

        } else {

            System.out.println("Both lines are not equal");
        }

        int result = line1.compareTo(line2);

        if (result == 0) {

            System.out.println("Both lines have equal length");

        } else if (result > 0) {

            System.out.println("First line is greater");

        } else {

            System.out.println("Second line is greater");
        }

        sc.close();
    }
}
