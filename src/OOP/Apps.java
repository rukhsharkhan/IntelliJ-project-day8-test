
package OOP;
class Delivery {
    protected String r;
    Delivery(String r) {
        this.r = r;
    }
    void send(String m) {
        System.out.println("Product delivered to: " + r);
    }
}
class Amazon extends Delivery {
    Amazon(String r) {
        super(r);
    }
    @Override
    void send(String m) {
        System.out.println("Amazon: Delivering " + m + " to " + r);
    }
}
class Flipkart extends Delivery {
    Flipkart(String r) {
        super(r);
    }
    @Override
    void send(String m) {
        System.out.println("Flipkart: Delivering " + m + " to " + r);
    }
}
class Myntra extends Delivery {
    Myntra(String r) {
        super(r);
    }
    @Override
    void send(String m) {
        System.out.println("Myntra: Delivering " + m + " to " + r);
    }
}
class Blinkit extends Delivery {
    Blinkit(String r) {
        super(r);
    }
    @Override
    void send(String m) {
        System.out.println("Blinkit: Delivering " + m + " to " + r);
    }
}
public class Apps {
    public static void main(String[] args) {

        Delivery[] w = {new Amazon("Rukhshar"), new Flipkart("krishna"), new Myntra("tharun"), new Blinkit("jyoti")};
        String[] p= {"Laptop", "Mobile", "Shoes", "Groceries"};
        for (int i = 0; i < w.length; i++) {
            w[i].send(p[i]);
        }
    }
}
