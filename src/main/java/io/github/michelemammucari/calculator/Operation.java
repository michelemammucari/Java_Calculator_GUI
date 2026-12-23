package io.github.michelemammucari.calculator;

import java.math.BigDecimal;
import java.math.MathContext;

/** The four operations offered by the calculator. */
public enum Operation {
    ADD("+", "Somma"),
    SUBTRACT("−", "Sottrazione"),
    MULTIPLY("×", "Moltiplicazione"),
    DIVIDE("÷", "Divisione");

    /** Enough digits to keep everyday decimal results exact. */
    private static final MathContext PRECISION = MathContext.DECIMAL128;

    private final String symbol;
    private final String displayName;

    Operation(String symbol, String displayName) {
        this.symbol = symbol;
        this.displayName = displayName;
    }

    public String symbol() {
        return symbol;
    }

    public String displayName() {
        return displayName;
    }

    /**
     * @throws ArithmeticException when dividing by zero
     */
    public BigDecimal apply(BigDecimal a, BigDecimal b) {
        return switch (this) {
            case ADD -> a.add(b, PRECISION);
            case SUBTRACT -> a.subtract(b, PRECISION);
            case MULTIPLY -> a.multiply(b, PRECISION);
            case DIVIDE -> a.divide(b, PRECISION);
        };
    }
}
