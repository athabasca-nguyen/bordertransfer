import java.math.BigDecimal;

/**
 * One transfer of money
 */
class Transfer {

    // The amount to send
    String amount = "";

    // The account that pays
    Account from;

    // The typed amount as a number. Dollar signs, commas and spaces are removed first.
    BigDecimal amountSent() {
        return new BigDecimal(amount.replaceAll("[$,\\s]", ""));
    }

    // What leaves the sender's account: the amount plus the fee
    BigDecimal totalTaken() {
        return amountSent().add(Bank.FEE);
    }
}
