package fotistsiou.java.algorithms.classics.factorialnumber;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class FactorialNumberTest {

    @ParameterizedTest(name = "{0}! = {1}")
    @CsvSource({
            "0,  1",
            "1,  1",
            "5,  120",
            "10, 3628800",
            "20, 2432902008176640000" // largest factorial that fits in a long
    })
    void computesFactorial(long n, long expected) {
        assertThat(FactorialNumber.factorial(n)).isEqualTo(expected);
    }

    @Test
    @DisplayName("Bug (documented, not fixed): 21! overflows long silently")
    void overflowsAfterTwenty() {
        assertThat(FactorialNumber.factorial(21)).isNegative();
    }
}
