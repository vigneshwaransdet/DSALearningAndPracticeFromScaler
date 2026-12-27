package arrays;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/**
 * [SAMPLE TEST FILE - Can be deleted later]
 * Shows how to write unit tests with JUnit 5 @Test.
 * TestNG @Test is also available in pom.xml whenever you prefer it.
 */
class SampleTwoSumTest {

    @Test
    void testBasicExample() {
        assertArrayEquals(new int[] { 0, 1 }, SampleTwoSum.twoSum(new int[] { 2, 7, 11, 15 }, 9));
    }

    @Test
    void testDuplicateValues() {
        assertArrayEquals(new int[] { 0, 1 }, SampleTwoSum.twoSum(new int[] { 3, 3 }, 6));
    }

    @Test
    void testNoSolution() {
        assertArrayEquals(new int[] {}, SampleTwoSum.twoSum(new int[] { 1, 2, 3 }, 10));
    }
}
