package fotistsiou.java.algorithms.classics.primenumbers;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

class HundredthPrimeTest {

    @ParameterizedTest(name = "prime #{0} is {1}")
    @CsvSource({
            "1,    2",
            "2,    3",
            "3,    5",
            "10,   29",
            "25,   97",
            "100,  541", // the original exercise
            "1000, 7919"
    })
    void findsNthPrime(int n, int expected) {
        assertThat(HundredthPrime.nthPrime(n)).isEqualTo(expected);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, Integer.MIN_VALUE})
    void rejectsNonPositiveN(int n) {
        assertThatThrownBy(() -> HundredthPrime.nthPrime(n))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("n must be >= 1");
    }
}
