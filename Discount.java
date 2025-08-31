public class Discount {
    private String code;
    private double percentage;
    private double flatAmount;

    public Discount(String code, double percentage, double flatAmount) {
        this.code = code;
        this.percentage = percentage;
        this.flatAmount = flatAmount;
    }

    public String getCode() { return code; }

    public double applyDiscount(double totalPrice) {
        double discounted = totalPrice;
        if (percentage > 0) discounted -= (totalPrice * percentage / 100.0);
        if (flatAmount > 0) discounted -= flatAmount;
        return Math.max(discounted, 0.0);
    }

    @Override
    public String toString() {
        return code + " [%" + percentage + ", flat=" + flatAmount + "]";
    }
}
