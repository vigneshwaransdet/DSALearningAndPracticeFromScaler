package arrays;

import java.util.HashMap;
import java.util.Map;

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
public class SampleTwoSum {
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
}
