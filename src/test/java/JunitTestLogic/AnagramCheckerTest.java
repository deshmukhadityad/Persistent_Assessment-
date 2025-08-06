package JunitTestLogic;
import org.junit.jupiter.api.Test;

import BusinessLogic.AnagramChecker;

import static org.junit.jupiter.api.Assertions.*;

public class AnagramCheckerTest {
	AnagramChecker checker = new AnagramChecker();

    @Test
    void testAreAnagramsTrue() {
        assertTrue(checker.areAnagrams("act", "cat"));
        assertTrue(checker.areAnagrams("Dormitory", "Dirty room"));
        assertTrue(checker.areAnagrams("Below", "Elbow"));
    }

    @Test
    void testAreAnagramsFalse() {
        assertFalse(checker.areAnagrams("Aditya", "Deshmukh"));
        assertFalse(checker.areAnagrams("persistent", "test"));
    }

    @Test
    void testNulls() {
        assertFalse(checker.areAnagrams(null, "abc"));
        assertFalse(checker.areAnagrams("abc", null));
        assertFalse(checker.areAnagrams(null, null));
    }

}
