import java.util.*;

class Market {

   
    private int productId;
    private String productName;
    private double price;
    private int quantity;

    
    public void setProductId(int id) {
        productId = id;
    }

    public void setProductName(String name) {
        productName = name;
    }

    public void setPrice(double p) {
        if (p > 0) {
            price = p;
        } else {
            System.out.println("Invalid price");
        }
    }

    public void setQuantity(int q) {
        if (q >= 0) {
            quantity = q;
        } else {
            System.out.println("Invalid quantity");
        }
    }

    
    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

  
    public double getTotalAmount() {
        return price * quantity;
    }
}

public class Main {
    public static void main(String[] args) {

        Market product = new Market();

        product.setProductId(500);
        product.setProductName("wheat");
        product.setPrice(30.0);
        product.setQuantity(5);

        System.out.println("Product ID    : " + product.getProductId());
        System.out.println("Product Name  : " + product.getProductName());
        System.out.println("Price         : " + product.getPrice());
        System.out.println("Quantity      : " + product.getQuantity());
        System.out.println("Total Amount  : " + product.getTotalAmount());
    }
}
