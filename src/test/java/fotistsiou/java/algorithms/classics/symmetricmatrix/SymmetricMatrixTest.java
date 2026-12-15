package fotistsiou.java.algorithms.classics.symmetricmatrix;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.params.provider.Arguments.arguments;

class SymmetricMatrixTest {

    static Stream<Arguments> cases() {
        return Stream.of(
                arguments("symmetric 3x3", new int[][]{{1, 2, 3}, {2, 5, 6}, {3, 6, 9}}, true),
                arguments("not symmetric 3x3", new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}, false),
                arguments("differs only in one corner", new int[][]{{0, 0, 1}, {0, 0, 0}, {2, 0, 0}}, false),
                arguments("diagonal values are ignored", new int[][]{{7, 1}, {1, -3}}, true),
                arguments("negatives", new int[][]{{0, -4}, {-4, 0}}, true),
                arguments("1x1", new int[][]{{42}}, true),
                arguments("empty 0x0", new int[][]{}, true)
        );
    }

    @ParameterizedTest(name = "{0} -> {2}")
    @MethodSource("cases")
    void checksSymmetry(String description, int[][] matrix, boolean expected) {
        assertThat(SymmetricMatrix.isSymmetric(matrix)).isEqualTo(expected);
    }

    @Test
    @DisplayName("Bug (documented, not fixed): a 2x3 matrix is silently checked as its 2x2 part and returns true")
    void nonSquareMatrixIsNotRejected() {
        int[][] matrix = {{1, 2, 3}, {2, 5, 6}};
        assertThat(SymmetricMatrix.isSymmetric(matrix)).isTrue();
    }

    @Test
    @DisplayName("Edge: a jagged matrix with a short row throws ArrayIndexOutOfBoundsException")
    void jaggedMatrixThrows() {
        int[][] matrix = {{1, 2, 3}, {2}, {3, 0, 1}};
        assertThatThrownBy(() -> SymmetricMatrix.isSymmetric(matrix))
                .isInstanceOf(ArrayIndexOutOfBoundsException.class);
    }
}
