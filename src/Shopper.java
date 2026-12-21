/**
 * Defines a purchasing role for users (interface-based abstraction and polymorphism).
 */
public interface Shopper extends Payable {
  int getId();

  String getName();

  ShoppingCart getCart();

  default Order checkout() throws QuickCartException {
    ShoppingCart cart = getCart();
    if (cart.isEmpty()) {
      throw new QuickCartException("Your cart is empty.");
    }

    cart.validateStock();
    double total = cart.calculateTotal();
    pay(total);

    for (int i = 0; i < cart.getItemCount(); i++) {
      cart.getItem(i).reduceStock(1);
    }
    Order order = new Order(this);
    OrderHistory.record(order);
    cart.clear();
    return order;
  }
}
