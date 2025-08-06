package JunitTestLogic;
import org.junit.jupiter.api.Test;

import BusinessLogic.EnglishDictionaryChecker;

import static org.junit.jupiter.api.Assertions.*;

public class EnglishDictionaryCheckerTest {
	
	EnglishDictionaryChecker checker =new EnglishDictionaryChecker();
	 @Test
	    void testValidEnglishWord() {
	        assertTrue(checker.isEnglishWord("Assert"));
	        assertTrue(checker.isEnglishWord("English"));
	    }

	    @Test
	    void testInvalidEnglishWord() {
	        assertFalse(checker.isEnglishWord("asdfasdegasxczx")); 
	        assertFalse(checker.isEnglishWord("adasgsadvcdaefasd"));
	    }

	    @Test
	    void testEmptyOrNull() {
	        assertFalse(checker.isEnglishWord(""));
	        assertFalse(checker.isEnglishWord(null));
	    }

}
