
import java.io.Serializable;

public class Orders implements Serializable {

    private static final long serialVersionUID = 1L;

    private String orderId;
    private String buyerId;
    private String flowerId;
    private int quantity;
    private Date orderDate;
    private OrderStatus status;

    public Orders(String orderId, String buyerId, String flowerId,
                  int quantity, Date orderDate, OrderStatus status) {

        this.orderId = orderId;
        this.buyerId = buyerId;
        this.flowerId = flowerId;
        this.quantity = quantity;
        this.orderDate = orderDate;
        this.status = status;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getBuyerId() {
        return buyerId;
    }

    public String getFlowerId() {
        return flowerId;
    }

    public int getQuantity() {
        return quantity;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public OrderStatus getStatus() {
        return status;
    }
}
