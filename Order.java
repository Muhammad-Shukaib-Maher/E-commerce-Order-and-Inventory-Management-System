import java.util.Map;
import java.util.HashMap;

public class Order {
    private int orderId;
    
    private Map<Integer, Integer> items;
    private String status;
    private String couponCode;

    public Order(int orderId, Map<Integer, Integer> items, String couponCode) {
        this.orderId = orderId;
        this.items = (items == null) ? new HashMap<>() : items;
        this.couponCode = couponCode;
        this.status = "Pending";
    }

    public Order(int orderId, Map<Integer, Integer> items) {
        this(orderId, items, null);
    }

    
    public int getOrderId() { return orderId; }
    public Map<Integer, Integer> getItems() { return items; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getCouponCode() { return couponCode; }
}
