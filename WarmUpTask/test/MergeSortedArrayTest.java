import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MergeSortedArrayTest {

    @Test
    public void testMergeSortedArray() {
        MergeSortedArray warmUp = new MergeSortedArray();
        assertArrayEquals(new int[]{1,2,3,4,5,6,8}, warmUp.merge(new int[]{1,3,5}, new int[]{2,4,6,8}));
        assertArrayEquals(new int[]{1},warmUp.merge(new int[]{}, new int[]{1}));
        assertArrayEquals(new int[]{1,1,1},warmUp.merge(new int[]{1,1}, new int[]{1}));
    }
}