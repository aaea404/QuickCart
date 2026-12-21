/**
 * Stores completed orders and prints buyer history and category sales (encapsulation).
 */
public final class OrderHistory {
  private static final int INITIAL_CAPACITY = 100;
  private static final String[] STANDARD_CATEGORIES = {
      "Electronics", "Smartphone", "Clothing", "Grocery", "Dairy"
  };
  private static Order[] orders = new Order[INITIAL_CAPACITY];
  private static int orderCount;

  private OrderHistory() {
  }

  public static void record(Order order) {
    if (order == null) {
      throw new IllegalArgumentException("Order cannot be null.");
    }
    if (orderCount == orders.length) {
      Order[] expanded = new Order[orders.length * 2];
      System.arraycopy(orders, 0, expanded, 0, orders.length);
      orders = expanded;
    }
    orders[orderCount++] = order;
  }

  public static void printForBuyer(int buyerId) {
    boolean found = false;
    for (int i = 0; i < orderCount; i++) {
      if (orders[i].getBuyerId() == buyerId) {
        System.out.println(orders[i]);
        found = true;
      }
    }
    if (!found) {
      System.out.println("No orders yet.");
    }
  }

  public static void printSalesReport() {
    System.out.println("--- SALES BY CATEGORY (before delivery & VAT) ---");
    int totalUnits = 0;
    double totalRevenue = 0;
    for (String category : STANDARD_CATEGORIES) {
      int units = 0;
      double revenue = 0;
      for (int i = 0; i < orderCount; i++) {
        Order order = orders[i];
        for (int j = 0; j < order.getLineCount(); j++) {
          OrderLine line = order.getLine(j);
          if (category.equals(line.getCategory())) {
            units++;
            revenue += line.getUnitPrice();
          }
        }
      }
      System.out.printf("%s %d unit(s) %.2f SAR%n", category, units, revenue);
      totalUnits += units;
      totalRevenue += revenue;
    }
    System.out.printf("ALL %d unit(s) %.2f SAR%n", totalUnits, totalRevenue);
    System.out.printf("Orders placed: %d%n", orderCount);
  }
}
