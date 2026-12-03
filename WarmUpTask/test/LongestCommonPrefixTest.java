import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestCommonPrefixTest {

    @Test
    public void testLongestCommonPrefix() {
        LongestCommonPrefix warmUp = new LongestCommonPrefix();
        assertEquals("fl",warmUp.commonPrefix(new String[]{"flower","flow","flight"}));
        assertEquals("",warmUp.commonPrefix(new String[]{"dog","racecar","car"}));
        assertEquals("alone",warmUp.commonPrefix(new String[]{"alone"}));
    }

}