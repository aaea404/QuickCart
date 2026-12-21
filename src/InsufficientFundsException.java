/**
 * Reports an account shortfall during checkout (checked exception specialization).
 */
public class InsufficientFundsException extends QuickCartException {
  private static final long serialVersionUID = 1L;

  private final double shortfall;

  public InsufficientFundsException(double requiredAmount, double availableAmount) {
    super(String.format(
        "Insufficient funds: required %.2f SAR, available %.2f SAR.",
        requiredAmount, availableAmount));
    this.shortfall = requiredAmount - availableAmount;
  }

  public double getShortfall() {
    return shortfall;
  }
}
