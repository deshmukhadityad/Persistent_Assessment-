package JunitTestLogic;
import org.junit.jupiter.api.Test;

import BusinessLogic.PalindromeChecker;

import static org.junit.jupiter.api.Assertions.*;

public class PalindromeCheckerTest {
	
	 PalindromeChecker checker = new PalindromeChecker();

	    @Test
	    void testPalindromeTrue() {
	        assertTrue(checker.isPalindrome("repaper"));
	        assertTrue(checker.isPalindrome("kayak"));
	        assertTrue(checker.isPalindrome("A man a plan a canal Panama"));
	    }

	    @Test
	    void testPalindromeFalse() {
	        assertFalse(checker.isPalindrome("Aditya"));
	        assertFalse(checker.isPalindrome("Persistent Test"));
	    }

	    @Test
	    void testNullAndEmpty() {
	        assertFalse(checker.isPalindrome(null));
	        assertTrue(checker.isPalindrome("")); 
	    }

}
