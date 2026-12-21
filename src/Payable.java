/**
 * Describes accounts that can accept funds and process payments (interface abstraction).
 */
public interface Payable {
  double getAvailableFunds();

  void pay(double amount) throws InsufficientFundsException;

  void addFunds(double amount);
}
