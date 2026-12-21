// Product is an abstract class because products share instance state and implemented behavior,
// and it can provide a constructor; an interface such as Discountable defines a capability
// without instance fields or constructors, and classes can implement multiple interfaces.
public abstract class Product {
  private int productId;
  private String name;
  private double price;
  private int stockQuantity;
  private static int nextId = 5000;

  Product(String name, double price, int stockQuantity) {
    if (price < 0) {
      throw new IllegalArgumentException("Price cannot be negative.");
    }
    if (stockQuantity < 0) {
      throw new IllegalArgumentException("Stock cannot be negative.");
    }
    this.productId = nextId++;
    this.name = name;
    this.price = price;
    this.stockQuantity = stockQuantity;
  }

  public String getName() {
    return name;
  }

  public double getPrice() {
    return price;
  }

  public void setPrice(double price) {
    if (price < 0) {
      throw new IllegalArgumentException("Price cannot be negative");
    }
    this.price = price;
  }

  public int getProductId() {
    return productId;
  }

  public int getStockQuantity() {
    return stockQuantity;
  }

  public void checkAvailability(int requested) throws ProductUnavailableException {
    if (requested <= 0) {
      throw new IllegalArgumentException("Quantity must be positive.");
    }
    if (requested > stockQuantity) {
      throw new OutOfStockException(this, requested);
    }
  }

  public void reduceStock(int quantity) throws ProductUnavailableException {
    if (quantity <= 0) {
      throw new IllegalArgumentException("Quantity must be positive.");
    }
    checkAvailability(quantity);
    stockQuantity -= quantity;
  }

  public void setStockQuantity(int stockQuantity) {
    if (stockQuantity < 0) {
      throw new IllegalArgumentException("Stock cannot be negative.");
    }
    this.stockQuantity = stockQuantity;
  }

  public int getTotalProducts() {
    return (nextId - 5000);
  }

  public abstract double calculateDeliveryFee();

  public abstract String getCategory();

  @Override
  public boolean equals(Object other) {
    if (!(other instanceof Product)) {
      return false;
    }
    Product product = (Product) other;
    return getCategory().equals(product.getCategory()) && name.equalsIgnoreCase(product.name);
  }

  @Override
  public String toString() {
    return String.format("[%s] #%d %s | %.2f SAR | Stock: %d", getCategory(), productId, name, price,
        stockQuantity);
  }

  public void restock(int quantity) {
    if (quantity <= 0) {
      throw new IllegalArgumentException("Quantity must be positive.");
    }
    stockQuantity += quantity;
  }
}
