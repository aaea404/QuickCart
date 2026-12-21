import java.util.Scanner;

/**
 * Represents a corporate shopper using a credit account and owned cart (inheritance and composition).
 */
public class BusinessCustomerRepresentative extends User implements Shopper {
  private String companyName;
  private String taxId;
  private double creditLimit;
  private double creditUsed;
  private ShoppingCart cart;

  BusinessCustomerRepresentative(
      String name, String companyName, String taxId, double creditLimit) {
    super(name);
    this.companyName = companyName;
    this.taxId = taxId;
    this.creditLimit = creditLimit;
    this.creditUsed = 0;
    this.cart = new ShoppingCart(10);
  }

  @Override
  public ShoppingCart getCart() {
    return cart;
  }

  @Override
  public double getAvailableFunds() {
    return creditLimit - creditUsed;
  }

  @Override
  public void pay(double amount) throws InsufficientFundsException {
    if (amount > getAvailableFunds()) {
      throw new InsufficientFundsException(amount, getAvailableFunds());
    }
    creditUsed += amount;
  }

  @Override
  public void addFunds(double amount) {
    if (amount <= 0 || amount > creditUsed) {
      throw new IllegalArgumentException(String.format(
          "Repayment must be between 0 and the outstanding %.2f SAR.", creditUsed));
    }
    creditUsed -= amount;
  }

  public void requestCreditIncrease(double amount) {
    if (amount < 0) {
      throw new IllegalArgumentException("Amount cannot be negative");
    }
    creditLimit += amount;
  }

  public void totalNum() {
    System.out.printf("Total number of Business Customer Representatives: %d\n", getTotalUsers());
  }

  @Override
  public String getRole() {
    return "Corporate Rep";
  }

  @Override
  public String toString() {
    return String.format("%s | Company: %s | Credit: %.2f of %.2f SAR available",
        super.toString(), companyName, getAvailableFunds(), creditLimit);
  }

  @Override
  public void runSession(Scanner input, Inventory inventory) {
    System.out.printf("Corporate account: %s (Tax ID: %s)%n", companyName, taxId);
    ShoppingMenu.run(this, input, inventory);
  }
}
