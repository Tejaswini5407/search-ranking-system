
import java.util.*;

public class Document {

    // Unique document ID
    int id;

    // Original text of the document
    String content;

    // Stores word -> frequency
    Map<String, Integer> wordFreq;

    // Total number of words in the document
    int totalWords;

    // Constructor
    public Document(int id, String content) {
        this.id = id;
        this.content = content;
        this.wordFreq = new HashMap<>();
        buildFrequencyMap();
    }

    // Build frequency map for the document
    private void buildFrequencyMap() {
        String[] words = content.toLowerCase().split("\\s+");
        totalWords = words.length;

        for (String word : words) {
            wordFreq.put(word, wordFreq.getOrDefault(word, 0) + 1);
        }
    }

    // Calculate relevance score for a search query
    public double getScore(String[] queryWords) {
        int rawScore = 0;

        for (String q : queryWords) {
            rawScore += wordFreq.getOrDefault(q, 0);
        }

        // Normalize score by document length
        return totalWords == 0 ? 0 : (double) rawScore / totalWords;
    }
}
