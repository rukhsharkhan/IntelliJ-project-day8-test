package OOP;
class Student{
    private static String name="Rukhshi";
    public String getName(){
        return name;
    }
}

public class AccessDemo {
    public static void main(String[] args){
        Student s=new Student();
        System.out.println("Name in the Student Class "+s.getName());
    }
}
