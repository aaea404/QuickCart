/**
 * Reports an insufficient product quantity for checkout (exception specialization).
 */
public class OutOfStockException extends ProductUnavailableException {
  private static final long serialVersionUID = 1L;

  public OutOfStockException(Product product, int requestedQuantity) {
    super(String.format(
        "Only %d x %s left in stock; %d requested.",
        product.getStockQuantity(), product.getName(), requestedQuantity));
  }
}
