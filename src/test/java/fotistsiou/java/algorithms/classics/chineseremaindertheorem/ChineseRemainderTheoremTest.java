package fotistsiou.java.algorithms.classics.chineseremaindertheorem;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class ChineseRemainderTheoremTest {

    // The test computes the remainders itself, so each age checks the whole formula
    @ParameterizedTest(name = "age {0} is recovered from its remainders")
    @ValueSource(ints = {1, 10, 35, 42, 99, 104})
    void recoversAgeFromRemainders(int age) {
        assertThat(ChineseRemainderTheorem.age(age % 3, age % 5, age % 7)).isEqualTo(age);
    }

    @Test
    @DisplayName("Limitation: the result is modulo 105, so age 105 comes back as 0")
    void age105WrapsToZero() {
        assertThat(ChineseRemainderTheorem.age(0, 0, 0)).isZero();
    }
}
