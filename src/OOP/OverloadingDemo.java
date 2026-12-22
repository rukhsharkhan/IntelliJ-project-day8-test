package OOP;

class Calculator{
    int area(int a ,int b){
        if(a<0||b<0){
            return 0;
        }
        return a*b;
    }
    int area(int a){
        if(a<0){
            return 0;
        }
        return a*a;

    }
    double area(double a, double b){
        if(a<0||b<0){
            return 0;
        }
        return 0.5*a*b;
    }
}
public class OverloadingDemo {
    public static void main(String[] args){
        Calculator c= new Calculator();
       System.out.println("rectangle area " + c.area(2,5));
       System.out.println("Square area "+ c.area(4));
        System.out.println("trianle" + " area " +c.area(3.0,6.0));
    }
}
