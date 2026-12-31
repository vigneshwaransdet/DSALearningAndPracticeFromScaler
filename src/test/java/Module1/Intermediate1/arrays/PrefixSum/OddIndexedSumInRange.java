package Module1.Intermediate1.arrays.PrefixSum;

import java.util.Arrays;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class OddIndexedSumInRange {
    /*
     * Question (from Lecture Notes - Page 10 follow-up):
     *
     * Given an array A of size N and Q queries.
     * Query => (s, e)
     * For every query, calculate the sum of odd-indexed elements
     * in the range from index s to e (inclusive, 0-based indexing).
     *
     * Example:
     * A = [2, 3, 1, 6, 4, 5], Q = 4
     * (1, 3) -> 9
     * (2, 5) -> 11
     * (0, 4) -> 9
     * (3, 3) -> 6
     */

    // Optimized Approach (English):
    /*
     * Idea : Build an odd-indexed prefix sum array where prefixSum[i] stores the sum
     *        of all odd-indexed elements from 0 to i. Set prefixSum[0] = 0 (index 0 is even).
     *        If i is even, carry forward prefixSum[i - 1]; if i is odd, add arr[i].
     *        For each query (L, R): if L == 0 return prefixSum[R], else prefixSum[R] - prefixSum[L - 1].
     * TC   : O(N + Q) - O(N) to build prefixSumArray + O(Q) to answer queries.
     * SC   : O(N)     - Extra space for prefixSumArray.
     */

    // Optimized Approach (Tanglish):
    /*
     * Idea : Odd-indexed prefix sum array build panrom (prefixSum[i] = 0 to i odd index sum).
     *        prefixSum[0] = 0 (because index 0 even!).
     *        i even-ah irundha prefixSum[i - 1]-ah carry forward panrom; odd-ah irundha arr[i] add panrom.
     *        Ovvoru query (L, R)-kum: L == 0 na prefixSum[R], illana prefixSum[R] - prefixSum[L - 1].
     * TC   : O(N + Q) - Build panna O(N) + queries answer panna O(Q).
     * SC   : O(N)     - prefixSumArray-ku extra space.
     */

    @Test
    public void dryRunTest() {
        int[] arr = { 2, 3, 1, 6, 4, 5 };
        int[][] query = { { 1, 3 } };
        int[] expectedResult = { 9 };
        int[] actualResult = oddIndexedQuerySum(query, arr);
        Assertions.assertArrayEquals(expectedResult, actualResult);
    }

    @Test
    public void lectureExampleTest() {
        int[] arr = { 2, 3, 1, 6, 4, 5 };
        int[][] query = { { 1, 3 }, { 2, 5 }, { 0, 4 }, { 3, 3 } };
        int[] expectedResult = { 9, 11, 9, 6 };
        int[] actualResult = oddIndexedQuerySum(query, arr);
        Assertions.assertArrayEquals(expectedResult, actualResult);
    }

    @Test
    public void singleIndexEdgeCasesTest() {
        int[] arr = { 2, 3, 1, 6, 4, 5 };
        int[][] query = { { 0, 0 }, { 1, 1 }, { 4, 4 }, { 5, 5 } };
        int[] expectedResult = { 0, 3, 0, 5 };
        int[] actualResult = oddIndexedQuerySum(query, arr);
        Assertions.assertArrayEquals(expectedResult, actualResult);
    }

    public int[] oddIndexedQuerySum(int[][] query, int[] arr) {
        int[] prefixSumArray = new int[arr.length];
        prefixSumArray[0] = 0;
        for (int i = 1; i < arr.length; i++) {
            if (i % 2 == 0) {
                prefixSumArray[i] = prefixSumArray[i - 1];
            } else {
                prefixSumArray[i] = prefixSumArray[i - 1] + arr[i];
            }
        }
        System.out.println(Arrays.toString(prefixSumArray));

        int[] result = new int[query.length];
        for (int i = 0; i < query.length; i++) {
            int L = query[i][0];
            int R = query[i][1];

            if (L == 0) {
                result[i] = prefixSumArray[R];
            } else {
                result[i] = prefixSumArray[R] - prefixSumArray[L - 1];
            }
        }
        System.out.println(Arrays.toString(result));
        return result;
    }
}
