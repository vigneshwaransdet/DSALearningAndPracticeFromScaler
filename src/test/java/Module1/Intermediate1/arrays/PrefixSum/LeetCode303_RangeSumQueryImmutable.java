package Module1.Intermediate1.arrays.PrefixSum;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LeetCode303_RangeSumQueryImmutable {
    /*
     * LeetCode #303: Range Sum Query - Immutable
     * Link   : https://leetcode.com/problems/range-sum-query-immutable/
     * Status : Accepted (15/15 testcases passed)
     * Stats  : Runtime 8 ms (Beats 83.94%) | Memory 46.99 MB (Beats 86.25%)
     * Date   : 2026-12-29
     */

    // English:
    /*
     * Idea : Store prefixSum as a class field and build it once in the constructor.
     *        Answer each sumRange(left, right) query in O(1) using:
     *        if left == 0 -> prefixSum[right], else prefixSum[right] - prefixSum[left - 1].
     * TC   : Constructor O(N), sumRange O(1)
     * SC   : O(N) for prefixSum array
     */

    // Tanglish:
    /*
     * Idea : prefixSum array-ah class field-ah declare panni constructor-la one time build panrom.
     *        Ovvoru sumRange(left, right) query-kum O(1)-la:
     *        left == 0 na prefixSum[right], illana prefixSum[right] - prefixSum[left - 1].
     * TC   : Constructor O(N), sumRange O(1)
     * SC   : O(N) prefixSum array-ku
     */

    static class NumArray {
        private int[] prefixSum;

        public NumArray(int[] nums) {
            prefixSum = new int[nums.length];
            prefixSum[0] = nums[0];
            for (int i = 1; i < nums.length; i++) {
                prefixSum[i] = prefixSum[i - 1] + nums[i];
            }
        }

        public int sumRange(int left, int right) {
            int sum = 0;
            if (left == 0) {
                sum = prefixSum[right];
            } else {
                sum = prefixSum[right] - prefixSum[left - 1];
            }
            return sum;
        }
    }

    @Test
    public void leetCodeExampleTest() {
        int[] nums = { -2, 0, 3, -5, 2, -1 };
        NumArray obj = new NumArray(nums);
        Assertions.assertEquals(1, obj.sumRange(0, 2));
        Assertions.assertEquals(-1, obj.sumRange(2, 5));
        Assertions.assertEquals(-3, obj.sumRange(0, 5));
    }
}
