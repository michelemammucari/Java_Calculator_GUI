import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/** Pins down the original results before the arithmetic is changed. */
class OperationTest {

    @ParameterizedTest(name = "{0} {1} {2} = {3}")
    @CsvSource({
            "12, ADD, 30, 42.0",
            "0.1, ADD, 0.2, 0.30000000000000004",
            "10, SUBTRACT, 4, 6.0",
            "7, MULTIPLY, 6, 42.0",
            "7, DIVIDE, 2, 3.5",
            "5, DIVIDE, 0, Infinity",
            "0, DIVIDE, 0, NaN",
    })
    void computes(String a, Operation operation, String b, String expected) {
        double result = operation.apply(Double.parseDouble(a), Double.parseDouble(b));
        assertEquals(expected, String.valueOf(result));
    }
}
