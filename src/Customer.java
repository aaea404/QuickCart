
import java.util.Scanner;

/**
 * Represents an individual shopper with a wallet and owned cart (inheritance and composition).
 */
public class Customer extends User implements Shopper {

    private double walletBalance;
    private ShoppingCart cart;

    // User's inherited getId() and getName() satisfy the corresponding Shopper methods.
    Customer() {
        this("unknown", 0);
    }

    Customer(String name, double walletBalance) {
        super(name);
        this.walletBalance = walletBalance;
        this.cart = new ShoppingCart(10);
    }

    @Override
    public void addFunds(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        walletBalance += amount;
    }

    public void totalNum() {
        System.out.printf("Total number of Customers: %d\n", getTotalUsers());
    }

    @Override
    public ShoppingCart getCart() {
        return cart;
    }

    public void addToCart(Product product) throws CartFullException {
        cart.addProduct(product);
    }

    public double getWalletBalance() {
        return walletBalance;
    }

    @Override
    public double getAvailableFunds() {
        return walletBalance;
    }

    @Override
    public void pay(double amount) throws InsufficientFundsException {
        if (amount > walletBalance) {
            throw new InsufficientFundsException(amount, walletBalance);
        }
        walletBalance -= amount;
    }

    @Override
    public String getRole() {
        return "Customer";
    }

    @Override
    public String toString() {
        return String.format("%s | Balance: %.2f SAR", super.toString(), walletBalance);
    }

    @Override
    public void runSession(Scanner input, Inventory inventory) {
        ShoppingMenu.run(this, input, inventory);
    }
}
