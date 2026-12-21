
/**
 * Marks products that support promotional price changes (interface-based capability).
 */
public interface Discountable {

    double MAX_DISCOUNT_PERCENT = 50;

    void applyDiscount(double percentage);

    static boolean isValidDiscount(double percentage) {
        return percentage > 0 && percentage <= MAX_DISCOUNT_PERCENT;
    }
}
