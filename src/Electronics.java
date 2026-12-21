/**
 * Represents an electronic product with a warranty and discount capability (inheritance).
 */
public class Electronics extends Product implements Discountable {
  private int warrantyMonths;
  private static int numElectronics = 0;

  Electronics() {
    this("unknown", 0, 0, 0);
  }

  Electronics(String name, double price, int stockQuantity, int warrantyMonths) {
    super(name, price, stockQuantity);
    this.warrantyMonths = warrantyMonths;
    numElectronics++;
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
  public double getPrice() {
    return super.getPrice();
  }

  public int getWarrantyMonths() {
    return warrantyMonths;
  }

  @Override
  public double calculateDeliveryFee() {
    return 25.0;
  }

  public void totalNum() {
    System.out.printf("Total number of Electronics: %d\n", numElectronics);
  }

  @Override
  public String getCategory() {
    return "Electronics";
  }

  @Override
  public String toString() {
    return String.format("%s | Warranty: %d months", super.toString(), warrantyMonths);
  }
}
