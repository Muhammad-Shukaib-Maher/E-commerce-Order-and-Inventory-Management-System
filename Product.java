public class Product {
    private int id;
    private String name;
    private double price;
    private int stock;
    private int sold;

    public Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.sold = 0;
    }


    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public int getSold() { return sold; }


    public void purchase(int quantity) {
        if (quantity > 0) this.stock += quantity;
    }


    public boolean sell(int quantity) {
        if (quantity <= 0) return false;
        if (stock >= quantity) {
            stock -= quantity;
            sold += quantity;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return id + " - " + name + " | Price: " + price +
               " | Stock: " + stock + " | Sold: " + sold;
    }
}
