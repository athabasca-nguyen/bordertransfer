import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * A demo bank
 */
class Bank {

    // The fee for every transfer, in USD
    static final BigDecimal FEE = new BigDecimal("5.00");

    // The sender's accounts
    final List<Account> accounts = new ArrayList<>(Arrays.asList(
            new Account("Everyday Checking", "USD", "4821", "1100.00"),
            new Account("Saving", "CAD", "3309", "2500.00"),
            new Account("Saving Plus", "CAD", "3390", "900.00")));
}
