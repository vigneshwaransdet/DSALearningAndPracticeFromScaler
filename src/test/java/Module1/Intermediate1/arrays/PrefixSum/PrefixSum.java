package Module1.Intermediate1.arrays.PrefixSum;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PrefixSum {
    /*
     * Given an integer array of size N & an integer Q
     * 
     * you will be asked Q no. of queries on this array
     * 
     * Query => l,r => Print sum of elements of the array
     * from index l to r (including both)
     */

    // Brute Force Approach (English):
    /*
     * Idea : For each query (L, R), iterate from L to R and calculate the sum.
     * TC : O(Q * N) - Q queries, each scans up to N elements in the worst case.
     * SC : O(1) - No extra space used (excluding the output array).
     * Constraints : 1 <= N <= 10^5, 1 <= Q <= 10^5
     *
     * What is TLE? : Time Limit Exceeded.
     *   - Platforms (Scaler / LeetCode) usually give ~1 second per test case.
     *   - A computer can run roughly ~10^8 operations (10 crore) in 1 second.
     *   - Here, in worst case: Q * N = 10^5 * 10^5 = 10^10 ops (1000 crore).
     *   - That takes ~100 seconds, so the platform stops the code -> TLE!
     *   - Thumb rule: <= 10^7 ops -> Pass | >= 10^9 ops -> Definitely TLE.
     */

    // Brute Force Approach (Tanglish):
    /*
     * Idea : Ovvoru query (L, R)-kum L to R loop pottu sum calculate panrom.
     * TC : O(Q * N) - Q queries, ovvoru query-kum worst case N elements scan aagum.
     * SC : O(1) - Output array thavira extra space illa.
     * Constraints : 1 <= N <= 10^5, 1 <= Q <= 10^5
     *
     * TLE na enna? : Time Limit Exceeded.
     *   - Scaler / LeetCode mari platforms usually ~1 second limit tharum.
     *   - Oru computer 1 sec-la roughly ~10^8 operations (10 crore) thaan run pannum.
     *   - Inga worst case-la: Q * N = 10^5 * 10^5 = 10^10 ops (1000 crore).
     *   - Ithu ~100 seconds edukkum, so platform code-ah stop panni TLE kodukum!
     *   - Thumb rule: <= 10^7 ops -> Pass | >= 10^9 ops -> Definitely TLE.
     */
    @Test
    public void bruteForceTest01() {
        int[] arr = { -3, 6, 2, 4, 5, 8, -9, 3, 1 };
        int[][] query = { { 4, 8 }, { 3, 7 }, { 1, 3 }, { 0, 4 }, { 7, 7 } };
        int[] prefixSumArr = new int[arr.length];
        int[] actualResult = querySum(query, prefixSumArr, arr);
        int[] expectedResult = { 8, 11, 12, 14, 3 };
        Assertions.assertArrayEquals(expectedResult, actualResult);
    }

    @Test
    public void bruteForceTest02() {
        int[] arr = { 2, 5, -1, 7, 1 };
        int[][] query = { { 0, 2 }, { 1, 3 }, { 2, 4 }, { 0, 4 } };
        int[] prefixSumArr = new int[arr.length];
        int[] actualResult = querySum(query, prefixSumArr, arr);
        int[] expectedResult = { 6, 11, 7, 14 };
        Assertions.assertArrayEquals(expectedResult, actualResult);
    }

    @Test
    public void bruteForceTest03() {
        int[] arr = { 2, 5, -1, 7, 1 };
        int[][] query = { { 1, 3 } };
        int[] prefixSumArr = new int[arr.length];
        int[] actualResult = querySum(query, prefixSumArr, arr);
        int[] expectedResult = { 11 };
        Assertions.assertArrayEquals(expectedResult, actualResult);
    }

    public int[] querySum(int[][] query, int[] prefixSumArr, int[] arr) {
        int[] result = new int[query.length];
        for (int i = 0; i < query.length; i++) {
            int sum = 0;
            int L = query[i][0];
            int R = query[i][1];

            for (int j = L; j <= R; j++) {
                sum += arr[j];
            }
            result[i] = sum;
            // System.out.println("Result is : " + sum);
        }
        return result;
    }
}
