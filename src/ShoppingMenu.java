
import java.io.IOException;
import java.util.Scanner;

/**
 * Presents purchasing actions for shoppers (menu-driven interaction and abstraction).
 */
public class ShoppingMenu {

    private static void removeFromCart(Shopper shopper, Scanner scanner) {
        try {
            int position = InputHelper.readInt(scanner, "Enter item position > ");
            Product removed = shopper.getCart().removeAt(position - 1);
            if (removed == null) {
                System.out.printf("There is no item at position %d.%n", position);
            } else {
                System.out.printf("Removed %s.%n", removed.getName());
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid position.");
            removeFromCart(shopper, scanner);
        }
    }

    private static void showInstallmentPreview(Shopper shopper, Scanner scanner) {
        try {
            int months = InputHelper.readInt(scanner, "Enter number of months > ");
            if (months <= 0) {
                // Lecture 5, slides 50-51: reject expected invalid input with a condition
                // instead
                // of catching ArithmeticException from division.
                System.out.println("Number of months must be at least 1.");
                return;
            }
            int monthlyPayment = (int) shopper.getCart().getSubtotal() / months;
            System.out.printf("Monthly payment: %d SAR%n", monthlyPayment);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number of months.");
            showInstallmentPreview(shopper, scanner);
        }
    }

    private static void addFunds(Shopper shopper, Scanner scanner) {
        try {
            double amount = InputHelper.readDouble(scanner, "Amount to add or repay > ");
            shopper.addFunds(amount);
            System.out.printf("Available funds: %.2f SAR%n", shopper.getAvailableFunds());
        } catch (NumberFormatException e) {
            System.out.println("Rejected: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }

    private static void checkoutFlow(Shopper shopper) throws IOException {
        try {
            final Order order = shopper.checkout();
            System.out.print(order.getReceiptText());
            String fileName = ReceiptWriter.save(order);
            System.out.println("Receipt saved to " + fileName);
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
            System.out.printf("Add at least %.2f SAR and try again.%n", e.getShortfall());
        } catch (ProductUnavailableException e) {
            System.out.println(e.getMessage());
            System.out.println("Remove the item from your cart and try again.");
        } catch (QuickCartException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println("Order placed, but the receipt could not be saved: "
                    + e.getMessage());
        } finally {
            System.out.println("--- Checkout session closed ---");
        }
    }

    private static void addToCart(Shopper shopper, Inventory inventory, Scanner scanner) {
        try {
            int productId = InputHelper.readInt(scanner, "Enter product ID > ");
            Product product = inventory.findById(productId);
            int quantity = InputHelper.readInt(scanner, "Enter quantity > ");
            String productName = product.getName();
            shopper.getCart().addProduct(product, quantity);
            System.out.printf("Added %d x %s to your cart.%n", quantity, productName);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid product ID or quantity.");
            addToCart(shopper, inventory, scanner);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            // Lecture 5, slides 50-51: handle expected missing-product and capacity cases
            // with their
            // specific exceptions, rather than the old NullPointerException workaround.
        } catch (ProductNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (CartFullException e) {
            System.out.println(e.getMessage());
        }

    }

    private static void shopperMenu(Shopper shopper, Inventory inventory, Scanner scanner) {

        System.out.printf("Welcome, %s! Available funds: %.2f SAR%n",
                shopper.getName(), shopper.getAvailableFunds());
        while (true) {
            try {
                System.out.println("\n--- QuickCart Shopping Menu ---");
                System.out.println("1. Browse catalog");
                System.out.println("2. Add to cart");
                System.out.println("3. Remove from cart");
                System.out.println("4. View cart");
                System.out.println("5. Installment preview");
                System.out.println("6. Add funds / repay credit");
                System.out.println("7. Checkout");
                System.out.println("8. Order history");
                System.out.println("0. Logout");

                int option = InputHelper.readInt(scanner, "> ");

                switch (option) {
                    case 1:
                        inventory.printCatalog();
                        break;
                    case 2:
                        addToCart(shopper, inventory, scanner);
                        break;
                    case 3:
                        removeFromCart(shopper, scanner);
                        break;
                    case 4:
                        shopper.getCart().printCart();
                        break;
                    case 5:
                        showInstallmentPreview(shopper, scanner);
                        break;
                    case 6:
                        addFunds(shopper, scanner);
                        break;
                    case 7:
                        checkoutFlow(shopper);
                        break;
                    case 8:
                        OrderHistory.printForBuyer(shopper.getId());
                        break;
                    case 0:
                        System.out.println("Logged out.");
                        return;
                    default:
                        System.out.println("Unknown option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e);
            }
        }
    }

    // Employee is not a Shopper, so it cannot be passed to this method by mistake.
    public static void run(Shopper shopper, Scanner input, Inventory inventory) {
        shopperMenu(shopper, inventory, input);
    }

}
