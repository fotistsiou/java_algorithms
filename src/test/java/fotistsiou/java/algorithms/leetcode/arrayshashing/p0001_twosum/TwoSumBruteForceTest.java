package fotistsiou.java.algorithms.leetcode.arrayshashing.p0001_twosum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.params.provider.Arguments.arguments;

class TwoSumBruteForceTest {

    private final TwoSumBruteForce solution = new TwoSumBruteForce();

    static Stream<Arguments> cases() {
        return Stream.of(
                arguments("LeetCode example 1", new int[]{2, 7, 11, 15}, 9, new int[]{0, 1}),
                arguments("LeetCode example 2", new int[]{3, 2, 4}, 6, new int[]{1, 2}),
                arguments("LeetCode example 3", new int[]{3, 3}, 6, new int[]{0, 1}),
                arguments("negatives", new int[]{-1, -2, -3, -4, -5}, -8, new int[]{2, 4}),
                arguments("negative + positive", new int[]{-3, 4, 3, 90}, 0, new int[]{0, 2}),
                arguments("non-adjacent", new int[]{1, 5, 9, 3, 8}, 4, new int[]{0, 3}),
                arguments("duplicates, pair is not the first element", new int[]{1, 4, 4, 2}, 8, new int[]{1, 2}),
                arguments("zeros", new int[]{0, 4, 3, 0}, 0, new int[]{0, 3}),
                arguments("int bounds", new int[]{Integer.MAX_VALUE, 0, Integer.MIN_VALUE}, -1, new int[]{0, 2})
        );
    }

    @ParameterizedTest(name = "{0}: nums={1}, target={2} -> {3}")
    @MethodSource("cases")
    void findsIndicesOfThePair(String description, int[] nums, int target, int[] expected) {
        assertThat(solution.twoSum(nums, target)).containsExactly(expected);
    }

    @Test
    @DisplayName("Edge: no pair (LeetCode guarantees one, but the code returns an empty array)")
    void returnsEmptyWhenNoPair() {
        assertThat(solution.twoSum(new int[]{1, 2, 3}, 100)).isEmpty();
    }

    @Test
    @DisplayName("Edge: empty and single-element input return an empty array")
    void returnsEmptyForTooShortInput() {
        assertThat(solution.twoSum(new int[]{}, 0)).isEmpty();
        assertThat(solution.twoSum(new int[]{5}, 10)).isEmpty();
    }
}
