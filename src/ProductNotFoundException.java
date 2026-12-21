/**
 * Reports a product lookup failure and preserves the missing identifier (checked exception).
 */
public class ProductNotFoundException extends QuickCartException {
  private static final long serialVersionUID = 1L;

  private final int productId;

  public ProductNotFoundException(int productId) {
    super("No product with ID " + productId + " exists.");
    this.productId = productId;
  }

  public int getProductId() {
    return productId;
  }
}
