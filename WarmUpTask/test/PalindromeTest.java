import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PalindromeTest {
    private Palindrome warmUp;

    @BeforeEach
    void setUp() {
        warmUp = new Palindrome();
    }

    @Test
    public void testThatWhenIGetAString_returnsTrueIfItsAPalindrome(){
        assertTrue(warmUp.isPalindrome("A man, a plan, a canal: Panama"));
        assertTrue(warmUp.isPalindrome(""));
    }

    @Test
    public void testThatWhenIGetAString_returnsFalseIfItsNotAPalindrome(){
        assertFalse(warmUp.isPalindrome("race a car"));
    }

}