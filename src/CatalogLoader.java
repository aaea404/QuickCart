import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Parses catalog rows and loads valid products from a text file (data parsing).
 */
public class CatalogLoader {
  public static Product parseProduct(String[] fields) {
    String type = fields[0];
    if (!type.equals("Electronics") && !type.equals("Smartphone") && !type.equals("Clothing")
        && !type.equals("Grocery") && !type.equals("Dairy")) {
      throw new IllegalArgumentException("unknown product type '" + type + "'");
    }

    String name = fields[1];
    double price = Double.parseDouble(fields[2]);
    int stock = Integer.parseInt(fields[3]);

    switch (type) {
      case "Electronics":
        return new Electronics(name, price, stock, Integer.parseInt(fields[4]));
      case "Smartphone":
        return new Smartphone(name, price, stock, Integer.parseInt(fields[4]), fields[5],
            Integer.parseInt(fields[6]));
      case "Clothing":
        return new Clothing(name, price, stock, fields[4], fields[5]);
      case "Grocery":
        return new Grocery(name, price, stock, Double.parseDouble(fields[4]));
      case "Dairy":
        return new DairyProduct(name, price, stock, Double.parseDouble(fields[4]), fields[5],
            Boolean.parseBoolean(fields[6]));
      default:
        throw new IllegalArgumentException("unknown product type '" + type + "'");
    }
  }

  public static int load(String fileName, Inventory inventory) throws FileNotFoundException {
    Scanner fileScanner = null;
    int loadedCount = 0;
    try {
      fileScanner = new Scanner(new File(fileName));
      int lineNumber = 0;
      while (fileScanner.hasNextLine()) {
        String line = fileScanner.nextLine();
        lineNumber++;
        if (line.trim().isEmpty() || line.startsWith("#")) {
          continue;
        }

        String[] fields = line.split(",");
        try {
          Product product = parseProduct(fields);
          if (inventory.addProduct(product)) {
            loadedCount++;
          }
        } catch (NumberFormatException e) {
          System.out.printf("Line %d: bad number%n", lineNumber);
        // NumberFormatException extends IllegalArgumentException, so reversing these catches
        // causes the compiler error: "exception NumberFormatException has already been caught".
        } catch (IllegalArgumentException e) {
          System.out.printf("Line %d: %s%n", lineNumber, e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
          System.out.printf("Line %d: missing fields%n", lineNumber);
        }
      }
    } finally {
      if (fileScanner != null) {
        fileScanner.close();
      }
      System.out.println("Catalog file closed.");
    }
    return loadedCount;
  }
}
