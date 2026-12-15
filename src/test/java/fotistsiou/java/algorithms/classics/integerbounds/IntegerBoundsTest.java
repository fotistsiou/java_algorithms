package fotistsiou.java.algorithms.classics.integerbounds;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class IntegerBoundsTest {

    @Test
    void formulasMatchJavaConstants() {
        assertThat(IntegerBounds.maxInt()).isEqualTo(Integer.MAX_VALUE);
        assertThat(IntegerBounds.minInt()).isEqualTo(Integer.MIN_VALUE);
    }

    @Test
    void recognisesMax() {
        assertThat(IntegerBounds.describe("2147483647")).isEqualTo("Max Integer: 2147483647");
    }

    @Test
    void recognisesMin() {
        assertThat(IntegerBounds.describe("-2147483648")).isEqualTo("Min Integer: -2147483648");
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "42", "2147483646", "-2147483647"})
    void describesValuesInBetween(String input) {
        assertThat(IntegerBounds.describe(input))
                .startsWith("Integer between INT_MIN (-2147483648) and INT_MAX (2147483647): ")
                .endsWith(input);
    }

    @ParameterizedTest
    @ValueSource(strings = {"2147483648", "-2147483649"})
    void rejectsOutOfRange(String input) {
        assertThat(IntegerBounds.describe(input)).isEqualTo("Out of bounds integer value.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "", " 5", "4.2"})
    @DisplayName("Bug (documented, not fixed): non-numeric input is reported as 'out of bounds'")
    void nonNumericInputGetsMisleadingMessage(String input) {
        assertThat(IntegerBounds.describe(input)).isEqualTo("Out of bounds integer value.");
    }
}
