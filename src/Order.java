/**
 * Represents a completed purchase with immutable line-item snapshots (encapsulation and
 * composition).
 */
public class Order {
  private static int nextOrderId = 1;

  private final int orderId;
  private final String buyerName;
  private final int buyerId;
  private final OrderLine[] lines;
  private final double subtotal;
  private final double delivery;
  private final double vat;
  private final double total;

  public Order(Shopper shopper) {
    orderId = nextOrderId++;
    buyerName = shopper.getName();
    buyerId = shopper.getId();
    ShoppingCart cart = shopper.getCart();
    lines = new OrderLine[cart.getItemCount()];
    for (int i = 0; i < lines.length; i++) {
      lines[i] = new OrderLine(cart.getItem(i));
    }
    subtotal = cart.getSubtotal();
    delivery = cart.calculateDeliveryTotal();
    vat = cart.calculateVat();
    total = cart.calculateTotal();
  }

  public int getOrderId() {
    return orderId;
  }

  public int getBuyerId() {
    return buyerId;
  }

  public int getLineCount() {
    return lines.length;
  }

  public OrderLine getLine(int index) {
    if (index < 0 || index >= lines.length) {
      throw new IndexOutOfBoundsException("Order line index out of range: " + index);
    }
    return lines[index];
  }

  public double getTotal() {
    return total;
  }

  public String getReceiptText() {
    StringBuilder receipt = new StringBuilder();
    receipt.append(String.format("===== QuickCart Receipt #%d =====%n", orderId));
    receipt.append(String.format("Buyer: %s (ID: %d)%n", buyerName, buyerId));
    for (OrderLine line : lines) {
      receipt.append(String.format("%s %.2f SAR%n", line.getProductName(), line.getUnitPrice()));
    }
    receipt.append(String.format("Subtotal: %.2f SAR%n", subtotal));
    receipt.append(String.format("Delivery: %.2f SAR%n", delivery));
    receipt.append(String.format("VAT (15%%): %.2f SAR%n", vat));
    receipt.append(String.format("TOTAL: %.2f SAR%n", total));
    return receipt.toString();
  }

  @Override
  public String toString() {
    return String.format("Order #%d | %d item(s) | Total: %.2f SAR",
        orderId, lines.length, total);
  }
}
