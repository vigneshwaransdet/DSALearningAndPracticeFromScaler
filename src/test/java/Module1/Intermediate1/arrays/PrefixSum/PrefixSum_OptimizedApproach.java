package Module1.Intermediate1.arrays.PrefixSum;

import java.util.Arrays;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PrefixSum_OptimizedApproach {
    /*
     * Question (from Lecture Notes - page 3, 2) Optimise):
     *
     * Given the cumulative score of first 10 overs of a cricket match:
     * Over : 1, 2, 3, 4, 5, 6, 7, 8, 9, 10
     * Score : 2, 8, 14, 29, 31, 49, 65, 79, 88, 97
     *
     * Find the runs scored for each query:
     * 1) 7th over -> [7, 7] => 16
     * 2) 6th to 10th over -> [6, 10] => 66
     * 3) 10th over -> [10, 10] => 9
     * 4) 3rd to 6th over -> [3, 6] => 41
     */

    /*
     * Understanding Note (Tanglish):
     * - Normal array (non-cumulative, e.g. [2, 3, 4, 1] -> ovvoru over-la adicha
     * runs mattum):
     * First PrefixSumArray build pannanum -> [2, 5, 9, 10]
     * Apram query answer-ku subtract pannanum.
     *
     * - Cricket Score array (already cumulative, e.g. [2, 5, 9, 10] -> TV
     * scoreboard total):
     * Ithula already total add aagi iruku!
     * So PrefixSumArray thirumba build panna thevai illa -> direct-ah subtract
     * pannalaam.
     * (Thirumba PrefixSumArray build panna total mela total add aagi wrong
     * aagidum!)
     */

    @Test
    public void normalArraySampleTest() {
        // Non-cumulative array (0-based indexing, matching mentor's notes Page 1 & Page
        // 6)
        // Indices: 0, 1, 2, 3 -> PrefixSumArray: { 2, 5, 9, 10 }
        int[] runsPerOver = { 2, 3, 4, 1 };
        int[][] query = { { 2, 3 } };
        int[] expectedResult = { 5 }; // A[2] + A[3] = 4 + 1 = 5 (Prefix[3] - Prefix[1] = 10 - 5 = 5)
        int[] prefixSumArray = queryForProcessNonCumulativeArray(query, runsPerOver);
        int[] actualResult = queryRangeSumZeroBased(query, prefixSumArray);
        Assertions.assertArrayEquals(expectedResult, actualResult);
    }

    @Test
    public void cricketScoreDryRunTest() {
        int[] score = { 2, 5, 9, 10 };
        int[][] query = { { 2, 3 } };
        int[] actualResult = queryRunsForCumulativeArray(query, score);
        int[] expectedResult = { 7 };
        Assertions.assertArrayEquals(expectedResult, actualResult);
    }

    @Test
    public void cricketScoreTest01() {
        int[] score = { 2, 8, 14, 29, 31, 49, 65, 79, 88, 97 };
        int[][] query = { { 7, 7 }, { 6, 10 }, { 10, 10 }, { 3, 6 } };
        int[] actualResult = queryRunsForCumulativeArray(query, score);
        int[] expectedResult = { 16, 66, 9, 41 };
        Assertions.assertArrayEquals(expectedResult, actualResult);
    }

    @Test
    public void cricketScoreTest02() {
        int[] score = { 2, 8, 14, 29, 31, 49, 65, 79, 88, 97 };
        int[][] query = { { 1, 1 }, { 1, 5 }, { 1, 10 } };
        int[] actualResult = queryRunsForCumulativeArray(query, score);
        int[] expectedResult = { 2, 31, 97 };
        Assertions.assertArrayEquals(expectedResult, actualResult);
    }

    public int[] queryRunsForCumulativeArray(int[][] query, int[] score) {
        System.out.println("Score : " + Arrays.toString(score));
        int sum = 0;
        int[] result = new int[query.length];
        for (int i = 0; i < query.length; i++) {
            int L = query[i][0] - 1;
            int R = query[i][1] - 1;

            if (L == 0) {
                sum = score[R];
            } else {
                sum = score[R] - score[L - 1];
            }
            result[i] = sum;
        }
        return result;
    }

    public int[] queryForProcessNonCumulativeArray(int[][] query, int[] score) {
        int[] PrefixSumArray = new int[score.length];
        PrefixSumArray[0] = score[0];
        for (int i = 1; i < score.length; i++) {
            PrefixSumArray[i] = PrefixSumArray[i - 1] + score[i];
        }
        System.out.println("PrefixSumArray : " + Arrays.toString(PrefixSumArray));
        return PrefixSumArray;
    }

    // 0-based range sum query (matches mentor's notes Page 1 & Page 6)
    public int[] queryRangeSumZeroBased(int[][] query, int[] prefixSum) {
        int[] result = new int[query.length];
        for (int i = 0; i < query.length; i++) {
            int L = query[i][0];
            int R = query[i][1];
            if (L == 0) {
                result[i] = prefixSum[R];
            } else {
                result[i] = prefixSum[R] - prefixSum[L - 1];
            }
        }
        return result;
    }

    // Example: Space Optimization O(N) -> O(1) (from Lecture Notes - Page 7)
    // English: Modify the input array in-place instead of creating a new PrefixSumArray.
    //          (Always ask the interviewer before modifying the input array!)
    // Tanglish: Puthu PrefixSumArray create pannama input array A mela-ye overwrite panrom -> SC: O(1).
    //           (Interview-la input array modify panrathuku munnaadi permission kelunga!)
    @Test
    public void inPlacePrefixSumSpaceO1ExampleTest() {
        int[] arr = { 2, 5, -1, 7, 1 };
        buildPrefixSumInPlace(arr); // modifies arr in-place -> { 2, 7, 6, 13, 14 }
        Assertions.assertArrayEquals(new int[] { 2, 7, 6, 13, 14 }, arr);

        int[][] query = { { 1, 3 } };
        int[] actualResult = queryRangeSumZeroBased(query, arr);
        Assertions.assertArrayEquals(new int[] { 11 }, actualResult);
    }

    public void buildPrefixSumInPlace(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            arr[i] = arr[i - 1] + arr[i];
        }
    }
}
