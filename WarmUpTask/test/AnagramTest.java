import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AnagramTest {
    private Anagram warmUp;

    @BeforeEach
    void setUp() {
        warmUp = new Anagram();
    }

    @Test
    public void testThatWhenIGetAString_returnsTrueIfWordIsAnagram() {
        assertTrue(warmUp.isAnagram("listen","silent"));
    }

    @Test
    public void testThatWhenIGetAString_returnsFalseIfWordIsNotAnagram() {
        assertFalse(warmUp.isAnagram("rat","car"));
        assertFalse(warmUp.isAnagram("aab","abb"));
    }

}