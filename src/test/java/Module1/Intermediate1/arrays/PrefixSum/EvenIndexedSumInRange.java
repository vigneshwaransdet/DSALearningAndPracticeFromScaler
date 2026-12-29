package Module1.Intermediate1.arrays.PrefixSum;

import java.util.Arrays;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class EvenIndexedSumInRange {
    /*
     * Question (from Lecture Notes - Pages 8-10):
     *
     * Given an array A of size N and Q queries.
     * Query => (s, e)
     * For every query, calculate the sum of even-indexed elements
     * in the range from index s to e (inclusive, 0-based indexing).
     *
     * Example:
     * A = [2, 3, 1, 6, 4, 5], Q = 4
     * (1, 3) -> 1
     * (2, 5) -> 5
     * (0, 4) -> 7
     * (3, 3) -> 0
     */

    // Optimized Approach (English):
    /*
     * Idea : Build an even-indexed prefix sum array where prefixSum[i] stores the sum
     *        of all even-indexed elements from 0 to i. If i is odd, carry forward prefixSum[i - 1].
     *        For each query (L, R): if L == 0 return prefixSum[R], else prefixSum[R] - prefixSum[L - 1].
     * TC   : O(N + Q) - O(N) to build prefixSumArray + O(Q) to answer queries.
     * SC   : O(N)     - Extra space for prefixSumArray.
     */

    // Optimized Approach (Tanglish):
    /*
     * Idea : Even-indexed prefix sum array build panrom (prefixSum[i] = 0 to i even index sum).
     *        i odd-ah irundha prefixSum[i - 1]-ah appadiye carry forward panrom.
     *        Ovvoru query (L, R)-kum: L == 0 na prefixSum[R], illana prefixSum[R] - prefixSum[L - 1].
     * TC   : O(N + Q) - Build panna O(N) + queries answer panna O(Q).
     * SC   : O(N)     - prefixSumArray-ku extra space.
     */

    @Test
    public void dryRunTest() {
        int[] arr = { 2, 3, 1, 6, 4, 5 };
        int[][] query = { { 1, 3 } };
        int[] expectedResult = { 1 };
        int[] actualResult = evenIndexedQuerySum(query, arr);
        Assertions.assertArrayEquals(expectedResult, actualResult);
    }

    @Test
    public void lectureExampleTest() {
        int[] arr = { 2, 3, 1, 6, 4, 5 };
        int[][] query = { { 1, 3 }, { 2, 5 }, { 0, 4 }, { 3, 3 } };
        int[] expectedResult = { 1, 5, 7, 0 };
        int[] actualResult = evenIndexedQuerySum(query, arr);
        Assertions.assertArrayEquals(expectedResult, actualResult);
    }

    @Test
    public void singleIndexEdgeCasesTest() {
        int[] arr = { 2, 3, 1, 6, 4, 5 };
        int[][] query = { { 0, 0 }, { 1, 1 }, { 4, 4 }, { 5, 5 } };
        int[] expectedResult = { 2, 0, 4, 0 };
        int[] actualResult = evenIndexedQuerySum(query, arr);
        Assertions.assertArrayEquals(expectedResult, actualResult);
    }

    public int[] evenIndexedQuerySum(int[][] query, int[] arr) {
        int[] prefixSumArray = new int[arr.length];
        prefixSumArray[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (i % 2 == 0) {
                prefixSumArray[i] = prefixSumArray[i - 1] + arr[i];
            } else {
                prefixSumArray[i] = prefixSumArray[i - 1];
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
        return result;
    }
}
