/**
 * Represents refrigerated or shelf-stable dairy with expiry and discount behavior (interfaces).
 */
public class DairyProduct extends Grocery implements Perishable, Discountable {
  private String expirationDate;
  private boolean requiresRefrigeration;
  private static int numDairyProducts;

  DairyProduct() {
    this("unknown", 0, 0, 0, "unknown", false);
  }

  DairyProduct(
      String name,
      double price,
      int stockQuantity,
      double weightInKilos,
      String expirationDate,
      boolean requiresRefrigeration) {
    super(name, price, stockQuantity, weightInKilos);
    this.expirationDate = expirationDate;
    this.requiresRefrigeration = requiresRefrigeration;
    numDairyProducts++;
  }

  @Override
  public String getExpirationDate() {
    return expirationDate;
  }

  @Override
  public boolean needsRefrigeration() {
    return requiresRefrigeration;
  }

  @Override
  public void applyDiscount(double discount) {
    if (!Discountable.isValidDiscount(discount)) {
      throw new IllegalArgumentException(
          "Discount must be above 0 and at most " + MAX_DISCOUNT_PERCENT + "%.");
    }
    super.setPrice(super.getPrice() * ((100 - discount) / 100));
  }

  @Override
  public void checkAvailability(int requested) throws ProductUnavailableException {
    if (isExpired()) {
      throw new ExpiredProductException(this, expirationDate);
    }
    super.checkAvailability(requested);
  }

  @Override
  public double calculateDeliveryFee() {
    return super.calculateDeliveryFee() + (requiresRefrigeration ? 8.0 : 0.0);
  }

  @Override
  public String getCategory() {
    return "Dairy";
  }

  @Override
  public String toString() {
    return String.format("%s | Expiration: %s", super.toString(), expirationDate);
  }

  public void totalNum() {
    System.out.printf("Total number of Dairy Products: %d\n", numDairyProducts);
  }
}
