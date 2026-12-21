import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

/**
 * Runs focused checkout, snapshot, history, and edge-case checks (testing and encapsulation).
 */
public class StoreTest {
  public static void main(String[] args) throws QuickCartException {
    Order order = testImmutableReceiptAndHistory();
    testCheckoutAndCartEdgeCases();
    testEndOfInput();
    testOrderHistoryExpansion(order);
    System.out.println("All StoreTest checks passed.");
  }

  private static Order testImmutableReceiptAndHistory() throws QuickCartException {
    Clothing shirt = new Clothing("Cotton T-Shirt", 85.0, 10, "M", "Cotton");
    Customer buyer = new Customer("Khalid", 1000.0);
    buyer.getCart().addProduct(shirt, 2);

    Order order = buyer.checkout();
    String receiptBeforePromotion = order.getReceiptText();
    shirt.applyDiscount(50);
    String receiptAfterPromotion = order.getReceiptText();

    assertTrue(receiptBeforePromotion.equals(receiptAfterPromotion),
        "A promotion must not change an existing receipt.");
    assertTrue(order.getLineCount() == 2, "The order should preserve both cart units.");
    assertTrue(order.getLine(0).getUnitPrice() == 85.0, "The order line should keep its paid price.");
    assertTrue(order.getLine(0).getCategory().equals("Clothing"), "The category should be snapshotted.");
    assertTrue(shirt.getPrice() == 42.5, "The promotion should update the live product.");
    assertTrue(order.toString().equals("Order #1 | 2 item(s) | Total: 205.50 SAR"),
        "Order summary should include the frozen total.");

    System.out.println("--- Receipt before promotion ---");
    System.out.print(receiptBeforePromotion);
    System.out.println("--- Applying 50% promotion; receipt reprinted ---");
    System.out.print(receiptAfterPromotion);
    System.out.println("Receipt unchanged after promotion: "
        + receiptBeforePromotion.equals(receiptAfterPromotion));
    System.out.println("--- Buyer order history ---");
    OrderHistory.printForBuyer(buyer.getId());
    System.out.println("--- Sales report ---");
    String salesReport = captureOutput(OrderHistory::printSalesReport);
    System.out.print(salesReport);
    assertTrue(salesReport.contains("Clothing 2 unit(s) 170.00 SAR"),
        "Sales reporting should total category units and paid revenue.");
    assertTrue(salesReport.contains("ALL 2 unit(s) 170.00 SAR"),
        "Sales reporting should include a total row.");
    return order;
  }

  private static void testCheckoutAndCartEdgeCases() throws QuickCartException {
    Customer buyer = new Customer("Low Balance", 1.0);
    Product product = new Clothing("Test Shirt", 20.0, 3, "S", "Cotton");
    buyer.getCart().addProduct(product);
    try {
      buyer.checkout();
      throw new AssertionError("Checkout should reject insufficient funds.");
    } catch (InsufficientFundsException expected) {
      assertTrue(buyer.getCart().getItemCount() == 1, "Failed checkout must retain the cart.");
      assertTrue(product.getStockQuantity() == 3, "Failed checkout must not reduce stock.");
    } catch (QuickCartException unexpected) {
      throw new AssertionError("Unexpected checkout exception.", unexpected);
    }

    try {
      new Customer("Empty Cart", 100.0).checkout();
      throw new AssertionError("Checkout should reject an empty cart.");
    } catch (QuickCartException expected) {
      assertTrue("Your cart is empty.".equals(expected.getMessage()),
          "Empty checkout should explain the problem.");
    }

    ShoppingCart oneItemCart = new ShoppingCart(1);
    oneItemCart.addProduct(product);
    try {
      oneItemCart.addProduct(product);
      throw new AssertionError("A full cart should reject more products.");
    } catch (CartFullException expected) {
      assertTrue(oneItemCart.getItemCount() == 1, "A full-cart rejection must not change its contents.");
    }

    boolean rejectedInvalidIndex = false;
    try {
      oneItemCart.getItem(-1);
      throw new AssertionError("An invalid cart index should be rejected.");
    } catch (IndexOutOfBoundsException expected) {
      rejectedInvalidIndex = true;
    }
    assertTrue(rejectedInvalidIndex, "Invalid indexes should be reported with an exception.");
  }

  private static void testEndOfInput() {
    Scanner input = new Scanner("");
    assertTrue(InputHelper.readInt(input, "") == 0, "EOF integer input should return zero.");
    assertTrue(InputHelper.readDouble(input, "") == 0.0, "EOF decimal input should return zero.");
    assertTrue(InputHelper.readLine(input, "").isEmpty(), "EOF text input should return empty text.");
    input.close();
  }

  private static void testOrderHistoryExpansion(Order order) {
    for (int i = 0; i < 100; i++) {
      OrderHistory.record(order);
    }
    String history = captureOutput(() -> OrderHistory.printForBuyer(order.getBuyerId()));
    assertTrue(history.split("\\R").length == 101,
        "Order history should preserve all orders when its array expands.");

    int buyerWithoutOrders = new Customer("No Orders", 0.0).getId();
    String emptyHistory = captureOutput(() -> OrderHistory.printForBuyer(buyerWithoutOrders));
    assertTrue("No orders yet.".equals(emptyHistory.trim()),
        "A buyer without orders should receive the specified empty-history message.");
  }

  private static String captureOutput(Runnable action) {
    PrintStream originalOutput = System.out;
    ByteArrayOutputStream bytes = new ByteArrayOutputStream();
    try (PrintStream capturedOutput = new PrintStream(bytes)) {
      System.setOut(capturedOutput);
      action.run();
    } finally {
      System.setOut(originalOutput);
    }
    return bytes.toString();
  }

  private static void assertTrue(boolean condition, String message) {
    if (!condition) {
      throw new AssertionError(message);
    }
  }
}
