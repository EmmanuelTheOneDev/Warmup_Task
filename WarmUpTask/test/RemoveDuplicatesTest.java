import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RemoveDuplicatesTest {
    @Test
    void testRemoveDuplicates() {
        RemoveDuplicates warmUp = new RemoveDuplicates();
        assertEquals(4, warmUp.removeDuplicates(new int[]{1,1,2,3,3,4,}));
    }

}