package arrays;

import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/**
 * [SAMPLE TEST FILE - Can be deleted later]
 * Problem: Two Sum
 * Source: Sample / LeetCode #1
 * Topic: Arrays & Hashing
 * Pattern: HashMap (complement lookup)
 *
 * Approach:
 * Traverse the array once, storing each value and its index in a HashMap.
 * For each element, check if (target - nums[i]) already exists in the map.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
class SampleTwoSumTest {

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                return new int[] { seen.get(complement), i };
            }
            seen.put(nums[i], i);
        }
        return new int[] {};
    }

    @Test
    void testBasicExample() {
        assertArrayEquals(new int[] { 0, 1 }, twoSum(new int[] { 2, 7, 11, 15 }, 9));
    }

    @Test
    void testDuplicateValues() {
        assertArrayEquals(new int[] { 0, 1 }, twoSum(new int[] { 3, 3 }, 6));
    }

    @Test
    void testNoSolution() {
        assertArrayEquals(new int[] {}, twoSum(new int[] { 1, 2, 3 }, 10));
    }
}
