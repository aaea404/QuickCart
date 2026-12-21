/**
 * Represents apparel with sizing details and discount capability (inheritance and interfaces).
 */
public class Clothing extends Product implements Discountable {
  private String size;
  private String fabricType;
  private static int numClothing = 0;

  Clothing() {
    this("unknown", 0, 0, "unknown", "unknown");
  }

  Clothing(String name, double price, int stockQuantity, String size, String fabricType) {
    super(name, price, stockQuantity);
    this.size = size;
    this.fabricType = fabricType;
    numClothing++;
  }

  public boolean isSizeAvailable(String size) {
    if (size.equalsIgnoreCase(this.size))
      return true;
    else
      return false;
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

  public String getSize() {
    return size;
  }

  public String getFabricType() {
    return fabricType;
  }

  @Override
  public double calculateDeliveryFee() {
    return 5.0;
  }

  public void totalNum() {
    System.out.printf("Total number of Clothings: %d\n", numClothing);
  }

  @Override
  public String getCategory() {
    return "Clothing";
  }

  @Override
  public String toString() {
    return String.format("%s | Size: %s | Fabric: %s", super.toString(), size, fabricType);
  }
}
