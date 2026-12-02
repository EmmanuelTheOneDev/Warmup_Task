import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SecondLargestTest {
    private SecondLargest warmUp;

    @BeforeEach
    void setUp() {
        warmUp = new SecondLargest();
    }

    @Test
    public void testThatWhenIGetAnArrayOfNumberSecondLargestNumberIsReturned() {
        assertEquals(7, warmUp.getSecondLargest(new int[]{4,9,2,9,7}));
        assertEquals(-1,warmUp.getSecondLargest(new int[]{5,5,5}));
        assertEquals(1,warmUp.getSecondLargest(new int[]{1,2}));
    }

}