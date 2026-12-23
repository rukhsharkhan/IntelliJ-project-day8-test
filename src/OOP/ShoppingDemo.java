
package OOP;
interface Platform {
    boolean placeOrder(String product, double price);
}
class Amazon implements Platform {
    public boolean placeOrder(String product, double price) {
        System.out.println("Amazon Order Placed");
        System.out.println("Product: " + product);
        System.out.println("Price: Rs " + price);
        return true;
    }
}
class Flipkart implements Platform {
    public boolean placeOrder(String product, double price) {
        System.out.println("Flipkart Order Placed");
        System.out.println("Product: " + product);
        System.out.println("Price: Rs " + price);
        return true;
    }
}
class Alibaba implements Platform {
    public boolean placeOrder(String product, double price) {
        System.out.println("Alibaba Order Placed");
        System.out.println("Product: " + product);
        System.out.println("Price: Rs " + price);
        return true;
    }
}
class Meesho implements Platform {
    public boolean placeOrder(String product, double price) {
        System.out.println("Meesho Order Placed");
        System.out.println("Product: " + product);
        System.out.println("Price: Rs " + price);
        return true;
    }
}
class Blinkit implements Platform {
    public boolean placeOrder(String product, double price) {
        System.out.println("Blinkit Order Placed");
        System.out.println("Product: " + product);
        System.out.println("Price: Rs " + price);
        return true;
    }
}
class CheckoutTrolley {
    void buyProduct(String product, double price, Platform p) {
        if (price <= 0) {
            System.out.println("Platform: " + p.getClass().getSimpleName());
            System.out.println("Product: " + product);
            System.out.println("Price: Rs " + price);
            System.out.println("Order Failed.");
        }
        else if (p.placeOrder(product, price)) {
            System.out.println("Order Confirmed");
        }
        else {
            System.out.println("Platform: " + p.getClass().getSimpleName());
            System.out.println("Order Failed!");
        }
    }
}
public class ShoppingDemo {
    public static void main(String[] args) {
        CheckoutTrolley chkt = new CheckoutTrolley();
        chkt.buyProduct("Laptop", 55000, new Amazon());
        chkt.buyProduct("Mobile", 25000, new Flipkart());
        chkt.buyProduct("Headphones", -250, new Alibaba());
        chkt.buyProduct("Kurti", 799, new Meesho());
        chkt.buyProduct("Maggi", 60, new Blinkit());
    }
}
