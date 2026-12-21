
package OOP;

class StudentMarks {
    private int marks = 70;
    public void addMarks(int m) {
        if (m > 0 && marks + m <= 100) {
            marks = marks + m;
        }
    }
    public void removeMarks(int m) {
        if (m > 0 && m <= marks) {
            marks = marks - m;
        } else {
            System.out.println("Invalid marks");
        }
    }
    public int getMarks() {
        return marks;
    }
}
public class Students {
    public static void main(String[] args) {
        StudentMarks s = new StudentMarks();
        System.out.println("Marks before " + s.getMarks());
        s.addMarks(20);
        System.out.println("Marks after adding " + s.getMarks());
        s.removeMarks(10);
        System.out.println("Marks after removing " + s.getMarks());
        System.out.println("Final marks " + s.getMarks());
    }
}
