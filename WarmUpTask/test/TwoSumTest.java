import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TwoSumTest {

    @Test
    public void testTwoSum_returnsIndexOfDifferentItemsWhoAddUpToTarget(){
        TwoSum warmUp = new TwoSum();
        assertArrayEquals(new int[]{0,1}, warmUp.twoSum(new int[]{2,7,11,15,},9));
        assertArrayEquals(new int[]{1,2}, warmUp.twoSum(new int[]{3,2,4},6));
        assertArrayEquals(new int[]{-1,-1}, warmUp.twoSum(new int[]{1,2},10));
    }
}