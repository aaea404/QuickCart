/**
 * Base checked exception for expected QuickCart business failures (exception hierarchy).
 */
/*
  Throwable
    Exception
      QuickCartException
        InsufficientFundsException
        ProductNotFoundException
        CartFullException
        ProductUnavailableException
          OutOfStockException
          ExpiredProductException
 */
public class QuickCartException extends Exception {
  private static final long serialVersionUID = 1L;

  public QuickCartException(String message) {
    super(message);
  }
}
