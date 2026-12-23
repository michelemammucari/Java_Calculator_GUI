package io.github.michelemammucari.calculator;

import java.math.BigDecimal;
import java.math.MathContext;

/** The four operations offered by the calculator. */
public enum Operation {
    ADD, SUBTRACT, MULTIPLY, DIVIDE;

    /** Enough digits to keep everyday decimal results exact. */
    private static final MathContext PRECISION = MathContext.DECIMAL128;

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
