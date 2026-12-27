import java.math.BigDecimal;
import java.util.Locale;

/**
 * Text helpers for the BorderTransfer program
 */
class TextTools {

    // Writes money the same way everywhere, for example: USD 1,005.00
    static String money(String currency, BigDecimal amount) {
        return currency + " " + String.format(Locale.US, "%,.2f", amount);      // commas, and 2 digits after the dot
    }
}
