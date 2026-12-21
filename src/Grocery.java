/**
 * Represents a grocery item whose weight affects delivery fees (inheritance and polymorphism).
 */
public class Grocery extends Product {
  private double weightInKilos;
  private static int numGrocery = 0;

  Grocery() {
    this("unknown", 0, 0, 0);
  }

  Grocery(String name, double price, int stockQuantity, double weightInKilos) {
    super(name, price, stockQuantity);
    this.weightInKilos = weightInKilos;
    numGrocery++;
  }

  public double getWeightInKilos() {
    return weightInKilos;
  }

  @Override
  public double calculateDeliveryFee() {
    return 2.0 * weightInKilos;
  }

  @Override
  public String getCategory() {
    return "Grocery";
  }

  @Override
  public String toString() {
    return String.format("%s | Weight: %.2f kg", super.toString(), weightInKilos);
  }

  public void totalNum() {
    System.out.printf("Total number of Groceries: %d\n", numGrocery);
  }
}
