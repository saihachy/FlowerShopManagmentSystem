
import java.io.Serializable;

public class Buyer implements Serializable {

    private static final long serialVersionUID = 1L;

    private String buyerId;
    private String buyerName;
    private String phone;
    private String address;

    public Buyer(String buyerId, String buyerName, String phone, String address) {
        this.buyerId = buyerId;
        this.buyerName = buyerName;
        this.phone = phone;
        this.address = address;
    }

    public String getBuyerId() {
        return buyerId;
    }

    public String getBuyerName() {
        return buyerName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }
}
