package fotistsiou.java.algorithms.classics.herontrianglearea;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

class HeronTriangleAreaTest {

    // Doubles are compared with a tolerance, never with exact equality
    @ParameterizedTest(name = "sides ({0}, {1}, {2}) -> area {3}")
    @CsvSource({
            "3,   4,   5,   6.0",
            "5,   5,   5,   10.825317547305483",
            "10,  10,  12,  48.0",
            "0.5, 0.5, 0.5, 0.10825317547305482"
    })
    void computesArea(double a, double b, double c, double expected) {
        assertThat(new HeronTriangleArea(a, b, c).getArea()).isCloseTo(expected, within(1e-9));
    }

    @Test
    @DisplayName("Edge: degenerate triangle (a + b == c) has zero area")
    void degenerateTriangleHasZeroArea() {
        assertThat(new HeronTriangleArea(1, 2, 3).getArea()).isZero();
    }

    @Test
    @DisplayName("Edge: sides that cannot form a triangle give NaN, not an exception")
    void invalidTriangleGivesNaN() {
        assertThat(new HeronTriangleArea(1, 2, 10).getArea()).isNaN();
    }

    @Test
    @DisplayName("Bug (documented, not fixed): negative sides give a positive area")
    void negativeSidesGivePositiveArea() {
        assertThat(new HeronTriangleArea(-3, -4, -5).getArea()).isCloseTo(6.0, within(1e-9));
    }
}
