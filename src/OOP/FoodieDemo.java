
package OOP;

interface EatVeg {
    void eatVegFood(String food);
}
interface EatNonVeg{
    void eatNonVegFood(String food);
}
interface Cooking{
    void cookFood(String food);
}
interface Ordering {
    void orderFood(String food);
}
interface Dieting {
    void followDiet();
}
class Foodie implements EatVeg,EatNonVeg,Cooking, Ordering, Dieting {
    @Override
    public void eatVegFood(String food) {
        System.out.println("Eating " + food );
    }
    @Override
    public void eatNonVegFood(String food) {
        System.out.println("Eating " + food );
    }
    public void cookFood(String food) {
        System.out.println("Eating " + food );
    }
    @Override
    public void orderFood(String food) {
        System.out.println("Ordering " + food );
    }
    @Override
    public void followDiet() {
        System.out.println("Diet starts tomorrow");
    }
}
public class FoodieDemo {
    public static void main(String[] args) {
       Foodie f = new Foodie();

        f.eatVegFood("Paneer Curry with garlic Naan");
        f.eatNonVegFood("Mutton Biryani");
        f.cookFood("Maggi");
        f.orderFood("Pizza and Burger");
        f.followDiet();
    }
}
