import java.math.BigDecimal;

/**
 * One of the sender's own bank accounts
 */
class Account {

    final String name;                      // for example "Saving"
    final String currency;                  // "USD" or "CAD"
    final String last4;                     // the last 4 digits of the account number
    BigDecimal balance;                     // how much money is in the account

    Account(String name, String currency, String last4, String balance) {
        this.name = name;
        this.currency = currency;
        this.last4 = last4;
        this.balance = new BigDecimal(balance);
    }

    // For example: Saving (CAD) ...3309
    String shortName() {
        return name + " (" + currency + ") ..." + last4;
    }

    // For example: Saving (CAD) ...3309    CAD 2,500.00 available
    @Override
    public String toString() {
        return shortName() + "    " + TextTools.money(currency, balance) + " available";
    }
}
