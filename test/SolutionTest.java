import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {
    Solution2 classUnderTest = new Solution2();

    @Test
    void twoSum_2_7_11_15(){
        int[] inputArray = {2, 7, 11, 15};
        int target = 9;
        int[] expected = {1, 2};
        int[] actual = classUnderTest.twoSum(inputArray, target);

        assertArrayEquals(expected, actual);
    }

    @Test
    void twoSum_2_3_4(){
        int[] inputArray = {2, 3, 4};
        int target = 6;
        int[] expected = {1, 3};
        int[] actual = classUnderTest.twoSum(inputArray, target);

        assertArrayEquals(expected, actual);
    }

    @Test
    void twoSum_1_0(){
        int[] inputArray = {-1, 0};
        int target = -1;
        int[] expected = {1, 2};
        int[] actual = classUnderTest.twoSum(inputArray, target);

        assertArrayEquals(expected, actual);
    }

    @Test
    void twoSum_1_2_3_4_4_9_56_90(){
        int[] inputArray = {1,2,3,4,4,9,56,90};
        int target = 8;
        int[] expected = {4, 5};
        int[] actual = classUnderTest.twoSum(inputArray, target);

        assertArrayEquals(expected, actual);
    }
}