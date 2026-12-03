import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MoveZeroTest {

    @Test
    public void  testMoveZero() {
        MoveZero warmUp = new MoveZero();
        assertArrayEquals(new int[]{1,3,12,0,0}, warmUp.moveZeros(new int[]{0,1,0,3,12}));
        assertArrayEquals(new int[]{0,0}, warmUp.moveZeros(new int[]{0,0}));
        assertArrayEquals(new int[]{5}, warmUp.moveZeros(new int[]{5}));
    }
}