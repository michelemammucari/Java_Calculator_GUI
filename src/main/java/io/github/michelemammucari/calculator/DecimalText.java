package io.github.michelemammucari.calculator;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Optional;
import java.util.regex.Pattern;

/** Converts between the text typed or shown in the window and decimal numbers. */
public final class DecimalText {

    /** The exponent is capped so that no input can produce an unmanageably large number. */
    private static final Pattern NUMBER =
            Pattern.compile("[+-]?(\\d+([.,]\\d*)?|[.,]\\d+)([eE][+-]?\\d{1,4})?");

    private static final int MAX_FRACTIONAL_RESULT_DIGITS = 16;
    private static final int MAX_PLAIN_INTEGER_DIGITS = 34;
    private static final int MAX_LEADING_DECIMAL_ZEROS = 6;

    private DecimalText() {
    }

    /** Accepts both the dot and the comma as decimal separator; empty if the text is not a number. */
    public static Optional<BigDecimal> parse(String text) {
        String trimmed = text.strip();
        if (!NUMBER.matcher(trimmed).matches()) {
            return Optional.empty();
        }
        return Optional.of(new BigDecimal(trimmed.replace(',', '.')));
    }

    /** Drops trailing zeros and uses scientific notation only for very large or very small values. */
    public static String format(BigDecimal value) {
        BigDecimal rounded = value.stripTrailingZeros();
        if (rounded.scale() > 0) {
            int integerDigits = Math.max(0, rounded.precision() - rounded.scale());
            int digits = Math.max(MAX_FRACTIONAL_RESULT_DIGITS, integerDigits);
            rounded = rounded.round(new MathContext(digits, RoundingMode.HALF_EVEN)).stripTrailingZeros();
        }
        int exponent = rounded.precision() - rounded.scale() - 1;
        boolean plain = exponent < MAX_PLAIN_INTEGER_DIGITS && exponent >= -MAX_LEADING_DECIMAL_ZEROS;
        return plain ? rounded.toPlainString() : rounded.toString();
    }
}
