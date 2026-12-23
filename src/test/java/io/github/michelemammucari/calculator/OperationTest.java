package io.github.michelemammucari.calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class OperationTest {

    @ParameterizedTest(name = "{0} {1} {2} = {3}")
    @CsvSource({
            "12, ADD, 30, 42",
            "0.1, ADD, 0.2, 0.3",
            "9007199254740993, ADD, 0, 9007199254740993",
            "10, SUBTRACT, 4, 6",
            "0.3, SUBTRACT, 0.1, 0.2",
            "7, MULTIPLY, 6, 42",
            "1000000, MULTIPLY, 1000000, 1000000000000",
            "7, DIVIDE, 2, 3.5",
            "-7, DIVIDE, 2, -3.5",
            "0, DIVIDE, 5, 0",
            "1, DIVIDE, 3, 0.3333333333333333",
    })
    void computes(BigDecimal a, Operation operation, BigDecimal b, String expected) {
        assertEquals(expected, DecimalText.format(operation.apply(a, b)));
    }

    @ParameterizedTest
    @ValueSource(strings = {"5", "0"})
    void refusesToDivideByZero(BigDecimal dividend) {
        assertThrows(ArithmeticException.class, () -> Operation.DIVIDE.apply(dividend, BigDecimal.ZERO));
    }
}
