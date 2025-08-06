package BusinessLogic;
import java.util.Scanner;

public class StringCheckApp {
	 public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter first string: ");
	        String first = scanner.nextLine().trim();

	        System.out.print("Enter second string (press Enter to skip): ");
	        String second = scanner.nextLine().trim();

	        scanner.close();

	        EnglishDictionaryChecker dictionaryChecker = new EnglishDictionaryChecker();
	        PalindromeChecker palindromeChecker = new PalindromeChecker();
	        AnagramChecker anagramChecker = new AnagramChecker();

	        boolean firstIsWord = dictionaryChecker.isEnglishWord(first);
	        System.out.println("\"" + first + "\" is a valid English word? : " + firstIsWord);

	        if (second.isEmpty()) {
	            boolean isPalindrome = palindromeChecker.isPalindrome(first);
	            System.out.println("\"" + first + "\" is a palindrome? : " + isPalindrome);
	        } else {
	            boolean secondIsWord = dictionaryChecker.isEnglishWord(second);
	            System.out.println("\"" + second + "\" is a valid English word? : " + secondIsWord);

	            boolean areAnagrams = anagramChecker.areAnagrams(first, second);
	            System.out.println("\"" + first + "\" and \"" + second + "\" are anagrams? : " + areAnagrams);
	        }
	    }

}
