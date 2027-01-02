import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

/**
 * One transfer of money
 */
class Transfer {

    // The number of the transfer, for example "BT-1005". It is empty (null) until the check page opens.
    String reference;

    // Today, for example "2026-12-28"
    String date = LocalDate.now().toString();

    // Where the transfer is, for example "Draft"
    String status = Status.DRAFT;

    // The amount to send
    String amount = "";

    // The recipient's name
    String name = "";

    // The number that says which bank it is: the institution number in Canada, the routing number in the US
    String bankCode = "";

    // The transit number, which says which branch of the bank it is. Only Canada uses it.
    String transit = "";

    // The recipient's account number
    String accountNumber = "";

    // The direction. True: USD to CAD. False: CAD to USD.
    boolean toCanada = true;

    // The account that pays
    Account from;

    // The exchange rate. For example 1.35 means 1 USD buys 1.35 CAD.
    BigDecimal rate;

    // ---- Words that depend on the direction ----
    // "question ? a : b" is a short if. It gives a when the question is true, and b when it is false.

    // The currency that leaves the sender's account
    String sendCurrency() {
        return toCanada ? "USD" : "CAD";
    }

    // The currency that the recipient gets
    String receiveCurrency() {
        return toCanada ? "CAD" : "USD";
    }

    // The country where the recipient's bank is
    String country() {
        return toCanada ? "Canada" : "United States";
    }

    // ---- The math ----
    // Example with 1,000.00 USD at a rate of 1.35:
    //   amountSent()     1000.00
    //   totalTaken()     1005.00    (1000.00 plus the 5.00 fee)
    //   recipientGets()  1350.00    (1000.00 times 1.35)

    // The typed amount as a number. Dollar signs, commas and spaces are removed first.
    BigDecimal amountSent() {
        return new BigDecimal(amount.replaceAll("[$,\\s]", ""));
    }

    // What leaves the sender's account: the amount plus the fee
    BigDecimal totalTaken() {
        return amountSent().add(Bank.FEE);
    }

    // What the recipient gets at this transfer's own rate
    BigDecimal recipientGets() {
        return amountSent().multiply(rate).setScale(2, RoundingMode.HALF_UP);       // rounded to the nearest cent
    }

    // For example: 1 USD = 1.3500 CAD
    String rateText() {
        return "1 " + sendCurrency() + " = " + rate.setScale(4) + " " + receiveCurrency();
    }

    // The last 4 digits of the account number. The full number is not shown again, to keep it private.
    String last4() {
        String digits = TextTools.removeSpacesAndDashes(accountNumber);
        int start = Math.max(0, digits.length() - 4);               // never below 0, even for a very short number
        return digits.substring(start);
    }

    // True if nothing was typed yet, so nothing is lost by starting over
    boolean isEmpty() {
        String everythingTyped = amount + name + bankCode + transit + accountNumber;
        return everythingTyped.trim().isEmpty();
    }
}
