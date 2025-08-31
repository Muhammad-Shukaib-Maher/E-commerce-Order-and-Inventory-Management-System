import java.util.*;

public class ECommerceSystem {
    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager();
        DiscountManager discountManager = new DiscountManager();
        RecommendationGraph recGraph = new RecommendationGraph();

        manager.addProduct(new Product(1, "Laptop", 80000.0, 10));
        manager.addProduct(new Product(2, "Phone", 50000.0, 20));
        manager.addProduct(new Product(3, "Headphones", 2000.0, 50));

        discountManager.addCoupon(new Discount("SAVE10", 10, 0));
        discountManager.addCoupon(new Discount("FLAT200", 0, 200));

        recGraph.addRelation(1, 2);
        recGraph.addRelation(1, 3);

        Scanner sc = new Scanner(System.in);
        int orderCounter = 1;

        while (true) {
            System.out.println("\n=== E-Commerce System Menu ===");
            System.out.println("1. View products");
            System.out.println("2. View top seller");
            System.out.println("3. View quantity sold (product)");
            System.out.println("4. View quantity remaining (product)");
            System.out.println("5. Add product / Restock");
            System.out.println("6. Place order");
            System.out.println("7. View inventory stats");
            System.out.println("8. View sales report (per product)");
            System.out.println("9. Get recommendations for a product");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
                continue;
            }

            if (choice == 0) {
                System.out.println("Exiting... bye!");
                break;
            }

            switch (choice) {
                case 1:
                    manager.showAllProducts();
                    break;
                case 2:
                    manager.showTopSeller();
                    break;
                case 3:
                    System.out.print("Enter product id: ");
                    int pidSold = Integer.parseInt(sc.nextLine().trim());
                    System.out.println("Sold quantity for product " + pidSold + ": " + manager.getQuantitySold(pidSold));
                    break;
                case 4:
                    System.out.print("Enter product id: ");
                    int pidRemain = Integer.parseInt(sc.nextLine().trim());
                    System.out.println("Remaining stock for product " + pidRemain + ": " + manager.getQuantityRemaining(pidRemain));
                    break;
                case 5:
                    try {
                        System.out.print("Enter new product id: ");
                        int nid = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Enter name: ");
                        String nname = sc.nextLine().trim();
                        System.out.print("Enter price: ");
                        double nprice = Double.parseDouble(sc.nextLine().trim());
                        System.out.print("Enter stock qty: ");
                        int nstock = Integer.parseInt(sc.nextLine().trim());
                        manager.addProduct(new Product(nid, nname, nprice, nstock));
                        System.out.println("Product added/restocked.");
                    } catch (Exception e) {
                        System.out.println("Invalid data, aborted.");
                    }
                    break;
                case 6:
                    try {
                        Map<Integer, Integer> items = new HashMap<>();
                        System.out.print("How many distinct products in order? ");
                        int n = Integer.parseInt(sc.nextLine().trim());
                        for (int i = 0; i < n; i++) {
                            System.out.print("Product id: ");
                            int opid = Integer.parseInt(sc.nextLine().trim());
                            if (!manager.hasProduct(opid)) {
                                System.out.println("Product id " + opid + " not found. Skip.");
                                i--;
                                continue;
                            }
                            System.out.print("Quantity: ");
                            int oqty = Integer.parseInt(sc.nextLine().trim());
                            if (oqty <= 0) {
                                System.out.println("Quantity must be > 0. Try again.");
                                i--;
                                continue;
                            }
                            items.put(opid, items.getOrDefault(opid, 0) + oqty);
                        }
                        System.out.print("Enter coupon code (or press ENTER to skip): ");
                        String code = sc.nextLine().trim();
                        if (code.isEmpty()) code = null;

                        Order ord = new Order(orderCounter++, items, code);
                        manager.placeOrder(ord, discountManager);
                    } catch (Exception e) {
                        System.out.println("Invalid order input. Aborted.");
                    }
                    break;
                case 7:
                    manager.showInventoryStats();
                    break;
                case 8:
                    manager.showSalesReport();
                    break;
                case 9:
                    System.out.print("Enter product id for recommendations: ");
                    int rid = Integer.parseInt(sc.nextLine().trim());
                    List<Integer> recs = recGraph.recommend(rid);
                    System.out.println("Recommended with product " + rid + ": " + recs);
                    break;
                default:
                    System.out.println("Unknown option.");
            }
        }

        sc.close();
    }
}
