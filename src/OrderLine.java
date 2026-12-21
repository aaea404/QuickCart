/**
 * Immutable purchase-time details for one product (immutability and encapsulation).
 */
public final class OrderLine {
  private final String productName;
  private final String category;
  private final double unitPrice;

  public OrderLine(Product product) {
    if (product == null) {
      throw new IllegalArgumentException("Product cannot be null.");
    }
    productName = product.getName();
    category = product.getCategory();
    unitPrice = product.getPrice();
  }

  public String getProductName() {
    return productName;
  }

  public String getCategory() {
    return category;
  }

  public double getUnitPrice() {
    return unitPrice;
  }
}
