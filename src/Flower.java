
import java.io.Serializable;

public class Flower implements Serializable {

    private static final long serialVersionUID = 1L;

    private String flowerId;
    private String flowerName;
    private double price;
    private int stock;

    public Flower(String flowerId, String flowerName, double price, int stock) {
        this.flowerId = flowerId;
        this.flowerName = flowerName;
        this.price = price;
        this.stock = stock;
    }

    public String getFlowerId() {
        return flowerId;
    }

    public String getFlowerName() {
        return flowerName;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }
}
