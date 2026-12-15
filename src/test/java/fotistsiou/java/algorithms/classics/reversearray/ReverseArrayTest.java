package fotistsiou.java.algorithms.classics.reversearray;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.params.provider.Arguments.arguments;

class ReverseArrayTest {

    // @MethodSource: for inputs that don't fit in a CSV line (here, 2D arrays)
    static Stream<Arguments> cases() {
        return Stream.of(
                arguments("example from the task",
                        new int[][]{{0, 1, 2, 3}, {4, 5, 6, 7}, {8, 9, 10, 11}},
                        new int[][]{{3, 2, 1, 0}, {7, 6, 5, 4}, {11, 10, 9, 8}}),
                arguments("odd-length row keeps the middle element",
                        new int[][]{{1, 2, 3}},
                        new int[][]{{3, 2, 1}}),
                arguments("jagged rows of different lengths",
                        new int[][]{{1}, {1, 2}, {}},
                        new int[][]{{1}, {2, 1}, {}}),
                arguments("negatives and duplicates",
                        new int[][]{{-1, 5, 5, -7}},
                        new int[][]{{-7, 5, 5, -1}}),
                arguments("empty array",
                        new int[][]{},
                        new int[][]{})
        );
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("cases")
    void reversesEveryRowInPlace(String description, int[][] input, int[][] expected) {
        ReverseArray.reverseElements(input);
        assertThat(input).isDeepEqualTo(expected);
    }

    @Test
    @DisplayName("Edge: a null row is not handled (NullPointerException)")
    void nullRowThrows() {
        int[][] input = {{1, 2}, null};
        assertThatThrownBy(() -> ReverseArray.reverseElements(input))
                .isInstanceOf(NullPointerException.class);
    }
}
