/**
 * Holds a shopper's selected products and calculates checkout amounts (aggregation and encapsulation).
 */
class ShoppingCart {
  public static final double VAT_RATE = 0.15;

  private Product[] items;
  private int itemCount;

  public ShoppingCart(int capacity) {
    if (capacity <= 0) {
      throw new IllegalArgumentException("Cart capacity must be positive.");
    }
    items = new Product[capacity];
    itemCount = 0;
  }

  public void addProduct(Product product) throws CartFullException {
    addProduct(product, 1);
  }

  public void addProduct(Product product, int quantity) throws CartFullException {
    if (product == null) {
      throw new IllegalArgumentException("Product cannot be null.");
    }
    if (quantity <= 0) {
      throw new IllegalArgumentException("Quantity must be positive.");
    }
    if (items.length - itemCount < quantity) {
      throw new CartFullException(items.length);
    }
    for (int i = 0; i < quantity; i++) {
      items[itemCount++] = product;
    }
  }

  public int countOf(Product product) {
    int count = 0;
    for (int i = 0; i < itemCount; i++) {
      if (items[i].equals(product)) {
        count++;
      }
    }
    return count;
  }

  public void validateStock() throws ProductUnavailableException {
    for (int i = 0; i < itemCount; i++) {
      Product product = items[i];
      boolean alreadyValidated = false;
      for (int j = 0; j < i; j++) {
        if (items[j].equals(product)) {
          alreadyValidated = true;
          break;
        }
      }
      if (!alreadyValidated) {
        product.checkAvailability(countOf(product));
      }
    }
  }

  public boolean removeProduct(Product product) {
    for (int i = 0; i < itemCount; i++) {
      if (items[i].equals(product)) {
        for (int j = i; j < itemCount - 1; j++) {
          items[j] = items[j + 1];
        }
        items[--itemCount] = null;
        return true;
      }
    }
    return false;
  }

  public Product removeAt(int index) {
    // Lecture 5, slides 50-51: an invalid menu position is expected input, so range-check it
    // directly instead of using an exception catch for ordinary control flow.
    if (index < 0 || index >= itemCount) {
      return null;
    }
    Product removed = items[index];
    for (int i = index; i < itemCount - 1; i++) {
      items[i] = items[i + 1];
    }
    items[--itemCount] = null;
    return removed;
  }

  public int getItemCount() {
    return itemCount;
  }

  public Product getProductAt(int index) {
    if (index < 0 || index >= itemCount) {
      throw new IndexOutOfBoundsException("Cart item index out of range: " + index);
    }
    return items[index];
  }

  public Product getItem(int index) {
    return getProductAt(index);
  }

  public double getSubtotal() {
    double subtotal = 0;
    for (int i = 0; i < itemCount; i++) {
      subtotal += items[i].getPrice();
    }
    return subtotal;
  }

  public double calculateDeliveryTotal() {
    double deliveryTotal = 0;
    for (int i = 0; i < itemCount; i++) {
      deliveryTotal += items[i].calculateDeliveryFee();
    }
    return deliveryTotal;
  }

  public double calculateVat() {
    return getSubtotal() * VAT_RATE;
  }

  public double calculateTotal() {
    return getSubtotal() + calculateDeliveryTotal() + calculateVat();
  }

  public void printCart() {
    for (int i = 0; i < itemCount; i++) {
      System.out.println((i + 1) + ". " + items[i]);
    }
    System.out.printf("Subtotal: %.2f SAR | Delivery: %.2f SAR | VAT: %.2f SAR | Total: %.2f SAR%n",
        getSubtotal(), calculateDeliveryTotal(), calculateVat(), calculateTotal());
  }

  public void clear() {
    for (int i = 0; i < itemCount; i++) {
      items[i] = null;
    }
    itemCount = 0;
  }

  public boolean isEmpty() {
    return itemCount == 0;
  }
}
