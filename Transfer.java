import java.math.BigDecimal;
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

    // The institution number, which says which bank it is
    String bankCode = "";

    // The transit number, which says which branch of the bank it is
    String transit = "";

    // The recipient's account number
    String accountNumber = "";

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
