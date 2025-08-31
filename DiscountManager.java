import java.util.HashMap;

public class DiscountManager {
    private HashMap<String, Discount> coupons = new HashMap<>();

    public void addCoupon(Discount d) {
        if (d == null) return;
        coupons.put(d.getCode(), d);
    }

    public double applyCoupon(String code, double cartTotal) {
        if (code == null || code.isEmpty()) return cartTotal;
        Discount d = coupons.get(code);
        if (d == null) {
            System.out.println("❌ Invalid coupon code: " + code);
            return cartTotal;
        }
        return d.applyDiscount(cartTotal);
    }
}
