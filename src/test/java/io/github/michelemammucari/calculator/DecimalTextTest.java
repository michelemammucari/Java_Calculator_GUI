package io.github.michelemammucari.calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.Optional;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class DecimalTextTest {

    @ParameterizedTest
    @CsvSource(delimiter = '|', value = {
            "42|42", "-3|-3", "+3|3", "1.5|1.5", "1,5|1.5", ".5|0.5", ",5|0.5", "5.|5", "' 7 '|7", "1e3|1000",
    })
    void parsesNumbers(String text, BigDecimal expected) {
        Optional<BigDecimal> parsed = DecimalText.parse(text);
        assertTrue(parsed.isPresent());
        assertEquals(0, expected.compareTo(parsed.get()));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "", "  ", "abc", "-", ".", "1.2.3", "1.234,5", "1 000", "NaN", "Infinity", "10f", "0x1p3", "1e99999"
    })
    void rejectsAnythingElse(String text) {
        assertTrue(DecimalText.parse(text).isEmpty());
    }

    @ParameterizedTest
    @CsvSource({
            "42.0, 42",
            "0.000, 0",
            "100, 100",
            "1E+12, 1000000000000",
            "0.000001, 0.000001",
            "0.0000001, 1E-7",
            "1E+400, 1E+400",
            "0.66666666666666666666, 0.6666666666666667",
            "12345678901234567890, 12345678901234567890",
            "12345678901234567890.25, 12345678901234567890",
    })
    void formatsResults(BigDecimal value, String expected) {
        assertEquals(expected, DecimalText.format(value));
    }
}
