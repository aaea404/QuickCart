import java.time.LocalDate;

/**
 * Describes products with expiration and storage requirements (interface abstraction).
 */
public interface Perishable {
  String getExpirationDate();

  boolean needsRefrigeration();

  default boolean isExpired() {
    return getExpirationDate().compareTo(LocalDate.now().toString()) < 0;
  }
}
