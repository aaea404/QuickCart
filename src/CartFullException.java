/**
 * Reports that a shopper's cart has reached its capacity (checked exception).
 */
public class CartFullException extends QuickCartException {
  private static final long serialVersionUID = 1L;

  public CartFullException(int capacity) {
    super("Cart is full. Capacity: " + capacity + ".");
  }
}
