import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;
import org.junit.jupiter.api.Test;

class QuickCartTest {

    @Test
    void immutableReceiptAndSalesSnapshot() throws QuickCartException {
        Clothing shirt = new Clothing("Cotton T-Shirt", 85.0, 10, "M", "Cotton");
        Customer buyer = new Customer("Khalid", 1000.0);
        buyer.getCart().addProduct(shirt, 2);

        Order order = buyer.checkout();
        String receiptBeforePromotion = order.getReceiptText();
        shirt.applyDiscount(50);

        assertEquals(receiptBeforePromotion, order.getReceiptText());
        assertEquals(2, order.getLineCount());
        assertEquals(85.0, order.getLine(0).getUnitPrice());
        assertEquals("Clothing", order.getLine(0).getCategory());
        assertEquals(42.5, shirt.getPrice());

        String salesReport = captureOutput(OrderHistory::printSalesReport);
        assertTrue(salesReport.contains("Clothing 2 unit(s) 170.00 SAR"));
        assertTrue(salesReport.contains("ALL 2 unit(s) 170.00 SAR"));
    }

    @Test
    void checkoutAndCartRejectInvalidOperations() throws QuickCartException {
        Customer buyer = new Customer("Low Balance", 1.0);
        Product product = new Clothing("Test Shirt", 20.0, 3, "S", "Cotton");
        buyer.getCart().addProduct(product);

        assertThrows(InsufficientFundsException.class, buyer::checkout);
        assertEquals(1, buyer.getCart().getItemCount());
        assertEquals(3, product.getStockQuantity());

        Customer emptyBuyer = new Customer("Empty Cart", 100.0);
        QuickCartException emptyCartError =
                assertThrows(QuickCartException.class, emptyBuyer::checkout);
        assertEquals("Your cart is empty.", emptyCartError.getMessage());

        ShoppingCart oneItemCart = new ShoppingCart(1);
        oneItemCart.addProduct(product);
        assertThrows(CartFullException.class, () -> oneItemCart.addProduct(product));
        assertEquals(1, oneItemCart.getItemCount());
        assertThrows(IndexOutOfBoundsException.class, () -> oneItemCart.getItem(-1));
    }

    @Test
    void inputHelpersTreatEndOfFileAsSafeDefaults() {
        Scanner input = new Scanner("");
        assertEquals(0, InputHelper.readInt(input, ""));
        assertEquals(0.0, InputHelper.readDouble(input, ""));
        assertEquals("", InputHelper.readLine(input, ""));
        input.close();
    }

    private static String captureOutput(Runnable action) {
        PrintStream originalOutput = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream capturedOutput = new PrintStream(bytes)) {
            System.setOut(capturedOutput);
            action.run();
        } finally {
            System.setOut(originalOutput);
        }
        return bytes.toString();
    }
}

