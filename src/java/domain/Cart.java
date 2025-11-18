package domain;

import java.io.Serializable;

public class Cart implements Serializable {

    private String productID;
    private String imageName;
    private double price;
    private int quantity;

    public Cart() {
    }

    public Cart(String productID, String imageName, double price, int quantity) {
        this.productID = productID;
        this.imageName = imageName;
        this.price = price;
        this.quantity = quantity;
    }

    public String getProductID() {
        return productID;
    }

    public String getImageName() {
        return imageName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setProductID(String productID) {
        this.productID = productID;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Cart{"
                + ", ID: '" + productID + '\''
                + "Image Name: '" + imageName + '\''
                + "Price: '" + price + '\''
                + "Quantity: '" + quantity + '\''
                + '}';
    }
}
