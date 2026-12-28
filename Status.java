/**
 * The words that say where a transfer is
 */
class Status {

    static final String DRAFT = "Draft";                // still being typed, not sent
    static final String ACCEPTED = "Accepted";          // the bank has it but has not started

    // Explains a status in plain words
    static String meaning(String status) {
        switch (status) {
            case ACCEPTED:
                return "Your bank has the instruction. The money has NOT reached the recipient yet."
                        + " It can still be cancelled.";
            default:
                return "We do not know yet if the bank got this. Do not send it again. Check its status first.";
        }
    }
}
