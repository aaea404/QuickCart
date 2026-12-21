import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Persists an order's immutable receipt text (single-responsibility utility).
 */
public class ReceiptWriter {
  public static String save(Order order) throws IOException {
    Path receiptPath = Paths.get("receipts", "receipt_" + order.getOrderId() + ".txt");
    Files.createDirectories(receiptPath.getParent());
    try (BufferedWriter writer = Files.newBufferedWriter(receiptPath, StandardCharsets.UTF_8)) {
      writer.write(order.getReceiptText());
    }
    return receiptPath.toString();
  }
}
