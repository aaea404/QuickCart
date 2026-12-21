/**
 * Base exception for products that cannot be purchased (exception hierarchy).
 */
public class ProductUnavailableException extends QuickCartException {
  private static final long serialVersionUID = 1L;

  public ProductUnavailableException(String message) {
    super(message);
  }
}
