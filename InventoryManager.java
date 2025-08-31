import java.util.*;

public class InventoryManager {
    private HashMap<Integer, Product> inventory = new HashMap<>();
    private HashMap<Integer, Integer> sales = new HashMap<>();
    private PriorityQueue<Map.Entry<Integer, Integer>> topSellers;
    private int totalPurchased = 0;
    private int totalSold = 0;
    private Queue<Order> ordersQueue = new LinkedList<>();
    private HashMap<Integer, Double> revenuePerProduct = new HashMap<>();

    public InventoryManager() {
        topSellers = new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());
    }

    public void addProduct(Product p) {
        if (p == null) return;
        if (inventory.containsKey(p.getId())) {
            Product existing = inventory.get(p.getId());
            existing.purchase(p.getStock());
        } else {
            inventory.put(p.getId(), p);
        }
        totalPurchased += p.getStock();
    }


    public void placeOrder(Order order, DiscountManager discountManager) {
        if (order == null) return;
        ordersQueue.add(order);
        processNextOrder(discountManager);
    }


    public void processNextOrder(DiscountManager discountManager) {
        Order order = ordersQueue.poll();
        if (order == null) {
            System.out.println("No pending orders.");
            return;
        }

        Map<Integer, Integer> items = order.getItems();
 
        for (Map.Entry<Integer, Integer> e : items.entrySet()) {
            int pid = e.getKey();
            int qty = e.getValue();
            Product p = inventory.get(pid);
            if (p == null) {
                order.setStatus("Failed - Product " + pid + " not found");
                System.out.println("Order " + order.getOrderId() + " failed: product " + pid + " not found.");
                return;
            }
            if (p.getStock() < qty) {
                order.setStatus("Failed - Insufficient stock for product " + pid);
                System.out.println("Order " + order.getOrderId() + " failed: insufficient stock for product " + pid);
                return;
            }
        }


        double subtotal = 0.0;
        for (Map.Entry<Integer, Integer> e : items.entrySet()) {
            int pid = e.getKey();
            int qty = e.getValue();

            boolean sold = recordSale(pid, qty);
            if (!sold) {

                order.setStatus("Failed during processing");
                System.out.println("Order " + order.getOrderId() + " failed during processing.");
                return;
            }
            Product p = inventory.get(pid);
            subtotal += p.getPrice() * qty;
        }


        if (discountManager != null && order.getCouponCode() != null) {
            subtotal = discountManager.applyCoupon(order.getCouponCode(), subtotal);
        }

        order.setStatus("Processed");
        System.out.printf("Order %d processed successfully. Total (after discount if any): %.2f%n",
                          order.getOrderId(), subtotal);
    }


    public boolean recordSale(int productId, int quantity) {
        Product p = inventory.get(productId);
        if (p == null) {
            System.out.println("❌ Product not found (id=" + productId + ")");
            return false;
        }
        if (!p.sell(quantity)) {
            System.out.println("❌ Insufficient stock for " + p.getName());
            return false;
        }


        int newProductSold = p.getSold();
        sales.put(productId, newProductSold);

        totalSold += quantity;
        double addRevenue = p.getPrice() * quantity;
        revenuePerProduct.put(productId, revenuePerProduct.getOrDefault(productId, 0.0) + addRevenue);

        topSellers.clear();
        topSellers.addAll(sales.entrySet());
        return true;
    }


    public void showAllProducts() {
        System.out.println("\n📦 Available Products:");
        if (inventory.isEmpty()) {
            System.out.println("No products in inventory.");
            return;
        }
        for (Product p : inventory.values()) {
            System.out.println(p.toString());
        }
    }


    public void showInventoryStats() {
        int currentStockLeft = inventory.values().stream().mapToInt(Product::getStock).sum();
        System.out.println("\n📊 Inventory Report:");
        System.out.println("Total Purchased Stock (added): " + totalPurchased);
        System.out.println("Total Sold Stock: " + totalSold);
        System.out.println("Current Stock Left (sum of all products): " + currentStockLeft);
    }


    public void showTopSeller() {
        if (topSellers.isEmpty()) {
            System.out.println("No sales yet.");
            return;
        }
        Map.Entry<Integer, Integer> top = topSellers.peek();
        Product p = inventory.get(top.getKey());
        System.out.println("🔥 Top Seller: " + p.getName() + " | Sales: " + top.getValue());
    }


    public int getQuantitySold(int productId) {
        return sales.getOrDefault(productId, 0);
    }


    public int getQuantityRemaining(int productId) {
        Product p = inventory.get(productId);
        return (p == null) ? 0 : p.getStock();
    }


    public void showSalesReport() {
        System.out.println("\n📈 Sales Report (per product):");
        if (inventory.isEmpty()) {
            System.out.println("No products.");
            return;
        }
        System.out.printf("%-5s %-20s %-10s %-8s %-8s %-10s%n", "ID", "Name", "Price", "Sold", "Stock", "Revenue");
        for (Product p : inventory.values()) {
            int pid = p.getId();
            int soldCnt = p.getSold();
            int stock = p.getStock();
            double revenue = revenuePerProduct.getOrDefault(pid, 0.0);
            System.out.printf("%-5d %-20s %-10.2f %-8d %-8d %-10.2f%n",
                              pid, p.getName(), p.getPrice(), soldCnt, stock, revenue);
        }
    }


    public boolean hasProduct(int productId) {
        return inventory.containsKey(productId);
    }
}
