import java.time.Duration;
import java.time.Instant;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * The quote clock. A quote is a promise: "this exchange rate is good for 2 minutes".
 */
class Quote {

    // How long the promise lasts
    private static final int SECONDS = 120;

    // The exact moment when the promise runs out
    private Instant ends;

    // Starts a new promise, which lasts 2 minutes from now
    void restart() {
        ends = Instant.now().plusSeconds(SECONDS);
    }

    // For example: Quote valid until 3:15:20 PM (1:42 left)
    String text() {
        long left = Duration.between(Instant.now(), ends).getSeconds();
        if (left <= 0) return "\u26A0 Quote expired";               // \u26A0 is the warning triangle

        LocalTime endTime = LocalTime.from(ends.atZone(ZoneId.systemDefault()));
        String until = endTime.format(DateTimeFormatter.ofPattern("h:mm:ss a", Locale.US));
        long minutes = left / 60;
        long seconds = left % 60;                                   // % gives what is left over after dividing
        return String.format("Quote valid until %s (%d:%02d left)", until, minutes, seconds);
    }
}
