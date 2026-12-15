package fotistsiou.java.algorithms.classics.fibonaccinumber;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FibonacciNumberTest {

    @ParameterizedTest(name = "F({0}) = {1}")
    @CsvSource({
            "0,  0",
            "1,  1",
            "2,  1",
            "10, 55",
            "50, 12586269025",
            "92, 7540113804746346429" // largest Fibonacci number that fits in a long
    })
    void computesFibonacci(int n, long expected) {
        assertThat(FibonacciNumber.fibonacci(n)).isEqualTo(expected);
    }

    @Test
    @DisplayName("Bug (documented, not fixed): F(93) overflows long silently")
    void overflowsAfterNinetyTwo() {
        assertThat(FibonacciNumber.fibonacci(93)).isNegative();
    }

    @Test
    @DisplayName("Edge: negative n is not rejected (-1 returns -1, -2 fails on the cache size)")
    void negativeInputIsNotValidated() {
        assertThat(FibonacciNumber.fibonacci(-1)).isEqualTo(-1);
        assertThatThrownBy(() -> FibonacciNumber.fibonacci(-2))
                .isInstanceOf(NegativeArraySizeException.class);
    }
}
