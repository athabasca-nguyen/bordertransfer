import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * A demo bank
 */
class Bank {

    // The fee for every transfer, in the currency that is sent
    static final BigDecimal FEE = new BigDecimal("5.00");

    // The most you can send at one time, in the currency that is sent
    static final BigDecimal LIMIT = new BigDecimal("5000");

    // The sender's accounts
    final List<Account> accounts = new ArrayList<>(Arrays.asList(
            new Account("Everyday Checking", "USD", "4821", "1100.00"),
            new Account("Saving", "CAD", "3309", "2500.00"),
            new Account("Saving Plus", "CAD", "3390", "900.00")));

    // The sent transfers, the newest is first
    final List<Transfer> history = new ArrayList<>();

    // The number for the next transfer
    private int nextReferenceNumber = 1005;

    // All accounts that hold this currency
    List<Account> accountsIn(String currency) {
        List<Account> matches = new ArrayList<>();
        for (Account account : accounts) {
            if (account.currency.equals(currency)) matches.add(account);
        }
        return matches;
    }

    // The first account that holds this currency
    Account firstAccount(String currency) {
        List<Account> matches = accountsIn(currency);
        if (matches.isEmpty()) throw new IllegalStateException("No " + currency + " account");
        return matches.get(0);
    }

    // Today's made-up exchange rate for one direction
    BigDecimal rate(boolean toCanada) {
        if (toCanada) return new BigDecimal("1.35");                // 1 USD buys this many CAD
        else return new BigDecimal("0.74");                         // 1 CAD buys this many USD
    }

    // A reference that nobody has used yet: BT-1005, then BT-1006, and so on
    String newReference() {
        String reference = "BT-" + nextReferenceNumber;
        nextReferenceNumber = nextReferenceNumber + 1;
        return reference;
    }

    // Sends a transfer: the total leaves the account that pays.
    // A transfer that was already sent is ignored, so it can not be paid twice.
    void send(Transfer transfer) {
        if (history.contains(transfer)) return;
        history.add(0, transfer);

        transfer.from.balance = transfer.from.balance.subtract(transfer.totalTaken());
        transfer.status = Status.ACCEPTED;
    }
}
