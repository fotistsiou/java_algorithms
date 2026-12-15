package fotistsiou.java.algorithms.classics.perfectsquare;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class PerfectSquareTest {

    @ParameterizedTest(name = "first perfect square > {0} is {1}")
    @CsvSource({
            "1,     4",     // lower bound of the constraint
            "3,     4",
            "4,     9",     // a perfect square itself: must return the NEXT one
            "15,    16",
            "16,    25",
            "9999,  10000",
            "10000, 10201"  // upper bound of the constraint
    })
    void findsNextPerfectSquare(int n, int expected) {
        assertThat(PerfectSquare.nextPerfectSquare(n)).isEqualTo(expected);
    }

    @Test
    @DisplayName("Edge: outside the constraint, a negative N returns 0")
    void negativeInputReturnsZero() {
        assertThat(PerfectSquare.nextPerfectSquare(-5)).isZero();
    }
}
