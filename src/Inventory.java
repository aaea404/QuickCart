/**
 * Maintains the store's product collection and lookup operations (aggregation and encapsulation).
 */
class Inventory {
    private Product[] products;
    private int productCount;

    public Inventory(int capacity) {
        products = new Product[capacity];
        productCount = 0;
    }

    public boolean contains(Product product) {
        for (int i = 0; i < productCount; i++) {
            if (products[i].equals(product)) {
                return true;
            }
        }
        return false;
    }

    public int getProductCount() {
        return productCount;
    }

    public Product getProduct(int index) {
        if (index < 0 || index >= productCount) {
            throw new IndexOutOfBoundsException("Product index out of range: " + index);
        }
        return products[index];
    }

    public boolean addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        if (contains(product)) {
            throw new IllegalArgumentException(product.getName() + " is already in the catalog.");
        }
        if (productCount >= products.length) {
            throw new IllegalStateException("Inventory is full.");
        }
        products[productCount++] = product;
        return true;
    }

    public Product findById(int productId) throws ProductNotFoundException {
        for (int i = 0; i < productCount; i++) {
            if (products[i].getProductId() == productId) {
                return products[i];
            }
        }
        throw new ProductNotFoundException(productId);
    }

    public void printCatalog() {
        for (int i = 0; i < productCount; i++) {
            Product product = products[i];
            System.out.println(product);
        }
    }

    public void printLowStock(int threshold) {
        boolean foundLowStock = false;
        for (int i = 0; i < productCount; i++) {
            Product product = products[i];
            if (product.getStockQuantity() < threshold) {
                System.out.println("LOW STOCK: " + product);
                foundLowStock = true;
            }
        }
        if (!foundLowStock) {
            System.out.printf("All products have at least %d units in stock.%n", threshold);
        }
    }

}
