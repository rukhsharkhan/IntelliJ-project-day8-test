package OOP;
abstract class Shape{
    private final String name;
    Shape(String name){
        this.name=name;
    }
    abstract double area();
    String describe(){
        return name+" with area "+String.format("%.2f",area());
    }
}
class Circle extends Shape{
    private final double r;
    Circle(double r){
        super("Circle");
        this.r=r;
    }
    @Override
    double area() {
        return Math.PI*r*r;
    }
}
class Rectangle extends Shape{
    private final double a;
    private final double b;
    Rectangle (double a, double b){
        super("Rectangle");
        this.a=a;
        this.b=b;
    }
    @Override
    double area() {
        return a*b;
    }
}
class Square extends Shape{
    private final double a;
    Square(double a){
        super("Square");
        this.a=a;
    }
    @Override
    double area() {
        return a*a;
    }
}
public class ShapeDemo {
    void main(){
      Shape[] s= {new Circle(2),new Rectangle(2,4),new Square(4)};
      for(Shape n:s){
          System.out.println((n.describe()));
      }
    }
}
