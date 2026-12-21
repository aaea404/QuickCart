/**
 * Represents a smartphone with operating-system and storage details (inheritance and polymorphism).
 */
public class Smartphone extends Electronics {
  private String operatingSystem;
  private int storageCapacity;
  private static int smartphoneCount;

  Smartphone() {
    this("unknown", 0, 0, 0, "unknown", 0);
  }

  Smartphone(
      String name,
      double price,
      int stockQuantity,
      int warrantyMonths,
      String operatingSystem,
      int storageCapacity) {
    super(name, price, stockQuantity, warrantyMonths);
    this.operatingSystem = operatingSystem;
    this.storageCapacity = storageCapacity;
    smartphoneCount++;
  }

  public String getOperatingSystem() {
    return operatingSystem;
  }

  public int getStorageCapacity() {
    return storageCapacity;
  }

  @Override
  public double calculateDeliveryFee() {
    return super.calculateDeliveryFee() + 15.0;
  }

  public void totalNum() {
    System.out.printf("Total number of Smartphones: %d\n", smartphoneCount);
  }

  @Override
  public String getCategory() {
    return "Smartphone";
  }

  @Override
  public String toString() {
    return String.format("%s | OS: %s | Storage: %d GB", super.toString(), operatingSystem, storageCapacity);
  }
}
