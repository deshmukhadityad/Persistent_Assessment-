package BusinessLogic;
import java.util.Arrays;

public class AnagramChecker {
	/**
     * Checks if two strings are anagrams, ignoring case and non-alphabetic characters.
     *
     * @param s1 first string
     * @param s2 second string
     * @return true if anagrams, false otherwise
     */
    public boolean areAnagrams(String s1, String s2) {
        if (s1 == null || s2 == null) return false;
        char[] arr1 = s1.replaceAll("[^a-zA-Z]", "").toLowerCase().toCharArray();
        char[] arr2 = s2.replaceAll("[^a-zA-Z]", "").toLowerCase().toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        return Arrays.equals(arr1, arr2);
    }
}
