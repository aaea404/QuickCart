/**
 * Reports an expired product that cannot be sold (exception specialization).
 */
public class ExpiredProductException extends ProductUnavailableException {
  private static final long serialVersionUID = 1L;

  public ExpiredProductException(Product product, String expirationDate) {
    super(String.format("%s expired on %s.", product.getName(), expirationDate));
  }
}
