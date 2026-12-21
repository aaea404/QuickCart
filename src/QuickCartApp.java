
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Seeds QuickCart and coordinates user sessions (application entry point and polymorphism).
 */
public class QuickCartApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Inventory inventory = new Inventory(20);
    private static final User[] users = new User[10];
    private static int userCount;

    public static void main(String[] args) {
        seedData();
        runLoginLoop();
    }

    private static void seedData() {
        try {
            int loadedCount = CatalogLoader.load("catalog.txt", inventory);
            System.out.printf("Loaded %d products from catalog.txt%n", loadedCount);
        } catch (FileNotFoundException e) {
            System.out.println("catalog.txt not found - using built-in sample products.");
            inventory.addProduct(new Electronics("Desk Fan", 120.0, 45, 12));
            inventory.addProduct(new Smartphone("Galaxy S24", 3500.0, 10, 24, "Android", 256));
            inventory.addProduct(new Clothing("Cotton T-Shirt", 85.0, 100, "M", "Cotton"));
            inventory.addProduct(new Grocery("Rice Bag", 45.0, 60, 10.0));
            inventory.addProduct(new DairyProduct("Fresh Milk", 8.0, 30, 1.0, "2026-12-20", true));
        }

        users[userCount++] = new Customer("Khalid", 1500.0);
        users[userCount++] = new Customer("Sara", 2000.0);
        users[userCount++] = new Employee("Ahmed", 8500.0);
        users[userCount++] = new BusinessCustomerRepresentative("Mona", "TechCorp", "TX-7781", 50000.0);
    }

    private static User findUser(int id) {
        for (int i = 0; i < userCount; i++) {
            if (users[i].getId() == id) {
                return users[i];
            }
        }
        return null;
    }

    private static void runLoginLoop() {
        while (true) {
            try {
                int id = InputHelper.readInt(scanner, "Enter your user ID (0 to exit) > ");
                if (id == 0) {
                    System.out.println("Goodbye!");
                    return;
                }

                User user = findUser(id);
                if (user == null) {
                    System.out.printf("No user with ID %d.%n", id);
                } else {
                    // Adding a Manager role would change 0 lines in QuickCartApp.
                    user.runSession(scanner, inventory);
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
            }
        }
    }

}
