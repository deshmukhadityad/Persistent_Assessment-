package BusinessLogic;

import java.io.IOException;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ClassicHttpResponse;

public class EnglishDictionaryChecker {

    private static final String DICTIONARY_API_TEMPLATE = "https://api.dictionaryapi.dev/api/v2/entries/en/%s";

    /**
     * Checks if the given word is a valid English word by querying external dictionary API.
     * 
     * @param word the word to check
     * @return true if valid English word, false otherwise or on error
     */
    public boolean isEnglishWord(String word) {
    	if (word == null || word.isEmpty()) {
            return false;
        }
        String url = String.format(DICTIONARY_API_TEMPLATE, word.toLowerCase());
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(url);
            ClassicHttpResponse response = httpClient.execute(request);
            int statusCode = response.getCode();
            // API returns 200 if word found, 404 if not found
            return statusCode == 200;
        } catch (IOException e) {
            // In case of network or other IO error, treat as false or handle differently
            System.err.println("Error checking dictionary API: " + e.getMessage());
            return false;
        }
    }
}


