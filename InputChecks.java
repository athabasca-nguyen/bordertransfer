import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Input check helpers for the BorderTransfer program.
 */
class InputChecks {

    // Up to 9 digits, or digits with a comma
    private static final String AMOUNT_PATTERN = "(\\d{1,9}|\\d{1,3}(,\\d{3}){1,2})(\\.\\d{1,2})?";

    // Starts with a letter, then 1 to 59 more letters, spaces, dots, apostrophes or dashes.
    // \\p{L} means a letter in any language, so letters with accents are fine too.
    private static final String NAME_PATTERN = "[\\p{L}][\\p{L} .'-]{1,59}";

    static String amountError(Transfer draft) {
        String typed = draft.amount.replaceAll("[$\\s]", "");       // spaces and $ are ok
        if (typed.isEmpty()) return "Enter an amount, for example 250.00.";
        if (!typed.matches(AMOUNT_PATTERN)) return "Use numbers with a dot for cents, for example 1000.00.";

        // From here on the text is a real number, so it is safe to do math with it.
        if (draft.amountSent().signum() == 0) return "The amount must be more than zero.";

        // compareTo() above 0 means the amount is bigger than the limit.
        if (draft.amountSent().compareTo(Bank.LIMIT) > 0) {
            String currency = draft.sendCurrency();
            return "The most you can send at one time is " + TextTools.money(currency, Bank.LIMIT)
                    + ". You entered " + TextTools.money(currency, draft.amountSent()) + ".";
        }

        return null;
    }

    // True if the account can pay the total. A bad amount has its own message, so it is not judged here.
    static boolean enoughMoney(Transfer draft) {
        if (amountError(draft) != null) return true;
        return draft.from.balance.compareTo(draft.totalTaken()) >= 0;
    }

    // Checks step 1. The answer is a list of pairs: the key of the box, and the message to show under it.
    // The list is empty when everything is fine. A LinkedHashMap keeps the same order as the page.
    static Map<String, String> checkAmountStep(Transfer draft) {
        Map<String, String> problems = new LinkedHashMap<>();
        addProblem(problems, "amount", amountError(draft));
        addProblem(problems, "amount", enoughMoney(draft) ? null : "There is not enough money in this account.");
        return problems;
    }

    // Checks step 2. The list is empty when everything is fine.
    static Map<String, String> checkRecipientStep(Transfer draft) {
        Map<String, String> problems = new LinkedHashMap<>();
        addProblem(problems, "name", nameError(draft.name));

        // Each country has its own bank numbers
        if (draft.toCanada) {
            addProblem(problems, "bankCode", digitsError("institution number", draft.bankCode, 3, 3));
            addProblem(problems, "transit", digitsError("transit number", draft.transit, 5, 5));
            addProblem(problems, "accountNumber", digitsError("account number", draft.accountNumber, 7, 12));
        } else {
            addProblem(problems, "bankCode", digitsError("routing number", draft.bankCode, 9, 9));
            addProblem(problems, "accountNumber", digitsError("account number", draft.accountNumber, 4, 17));
        }
        return problems;
    }

    // The message for a bad name, or null if the name is fine
    private static String nameError(String name) {
        if (name.trim().matches(NAME_PATTERN)) return null;
        return "Enter the full name on the account. Use letters only.";
    }

    // The message for a bad bank number, or null if it is fine. "what" is the name of the number.
    // "min" and "max" are the fewest and the most digits allowed.
    private static String digitsError(String what, String typed, int min, int max) {
        String digits = TextTools.removeSpacesAndDashes(typed);
        String need = min == max ? "" + min : min + " to " + max;   // "3" or "7 to 12"

        if (digits.isEmpty()) return "Enter the " + what + ". It has " + need + " digits.";
        if (!digits.matches("[0-9]+")) return "The " + what + " can only have digits, 0 to 9.";
        if (digits.length() < min || digits.length() > max) {
            return "The " + what + " needs " + need + " digits. You entered " + digits.length() + ".";
        }
        return null;
    }

    // Adds a message to the list. null means there is no problem.
    private static void addProblem(Map<String, String> problems, String key, String message) {
        if (message != null) problems.put(key, message);
    }
}
