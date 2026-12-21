
import java.util.Scanner;

/**
 * Presents inventory, promotion, and reporting actions for staff (menu-driven interaction).
 */
public class StaffMenu {

    public static void run(User user, Scanner input, Inventory inventory) {
        while (true) {
            System.out.println("\n--- QuickCart Staff Menu ---");
            System.out.println("1. View inventory");
            System.out.println("2. Restock product");
            System.out.println("3. Add product");
            System.out.println("4. Low-stock report");
            System.out.println("5. Run promotion");
            System.out.println("6. Expiry audit");
            System.out.println("7. Sales report");
            System.out.println("0. Logout");

            int option = InputHelper.readInt(input, "> ");
            switch (option) {
                case 1:
                    inventory.printCatalog();
                    break;
                case 2:
                    restockProduct(input, inventory);
                    break;
                case 3:
                    addProduct(input, inventory);
                    break;
                case 4:
                    inventory.printLowStock(5);
                    break;
                case 5:
                    runPromotion(input, inventory);
                    break;
                case 6:
                    runExpiryAudit(inventory);
                    break;
                case 7:
                    OrderHistory.printSalesReport();
                    break;
                case 0:
                    System.out.println("Logged out.");
                    return;
                default:
                    System.out.println("Unknown option.");
            }
        }
    }

    private static void runPromotion(Scanner input, Inventory inventory) {
        double percentage = InputHelper.readDouble(input, "Discount percentage > ");
        if (!Discountable.isValidDiscount(percentage)) {
            System.out.printf("Discount must be above 0 and at most %.1f%%.%n",
                    Discountable.MAX_DISCOUNT_PERCENT);
            return;
        }

        int discountedCount = 0;
        for (int i = 0; i < inventory.getProductCount(); i++) {
            Product product = inventory.getProduct(i);
            if (product instanceof Discountable) {
                ((Discountable) product).applyDiscount(percentage);
                discountedCount++;
            }
        }
        System.out.printf("%d of %d products discounted by %s%%.%n",
                discountedCount, inventory.getProductCount(), percentage);
    }

    private static void runExpiryAudit(Inventory inventory) {
        for (int i = 0; i < inventory.getProductCount(); i++) {
            Product product = inventory.getProduct(i);
            if (product instanceof Perishable) {
                Perishable perishable = (Perishable) product;
                String temperature = perishable.needsRefrigeration()
                        ? "refrigerated"
                        : "room temperature";
                String status = perishable.isExpired() ? "EXPIRED - remove from shelf" : "OK";
                System.out.printf("%s | Expires: %s | %s | %s%n",
                        product.getName(), perishable.getExpirationDate(), temperature, status);
            }
        }
    }

    private static void restockProduct(Scanner input, Inventory inventory) {
        int productId = InputHelper.readInt(input, "Enter product ID > ");
        int quantity = InputHelper.readInt(input, "Enter quantity > ");
        try {
            Product product = inventory.findById(productId);
            product.restock(quantity);
            System.out.printf("Restocked %s.%n", product);
        } catch (ProductNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void addProduct(Scanner input, Inventory inventory) {
        String[] fields = InputHelper.readLine(input, "Enter product details > ").split(",");
        try {
            Product product = CatalogLoader.parseProduct(fields);
            if (inventory.addProduct(product)) {
                System.out.println("Catalog now contains: " + product);
            }
        } catch (NumberFormatException e) {
            System.out.println("Rejected: bad number");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println("Rejected: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Rejected: missing fields");
        }
    }
}
