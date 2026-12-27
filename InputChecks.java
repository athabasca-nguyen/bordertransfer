/**
 * Input check helpers for the BorderTransfer program.
 */
class InputChecks {

    // Up to 9 digits, or digits with a comma
    private static final String AMOUNT_PATTERN = "(\\d{1,9}|\\d{1,3}(,\\d{3}){1,2})(\\.\\d{1,2})?";

    static String amountError(Transfer draft) {
        String typed = draft.amount.replaceAll("[$\\s]", "");       // spaces and $ are ok
        if (typed.isEmpty()) return "Enter an amount, for example 250.00.";
        if (!typed.matches(AMOUNT_PATTERN)) return "Use numbers with a dot for cents, for example 1000.00.";

        return null;
    }
}
