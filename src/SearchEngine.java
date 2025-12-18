import java.util.*;

public class SearchEngine {

    // Stores all documents
    List<Document> documents;

    // Inverted index: word -> list of documents
    Map<String, List<Document>> invertedIndex;

    public SearchEngine() {
        documents = new ArrayList<>();
        invertedIndex = new HashMap<>();
    }

    // Add document and update inverted index
    public void addDocument(Document doc) {
        documents.add(doc);

        for (String word : doc.wordFreq.keySet()) {
            invertedIndex
                .computeIfAbsent(word, k -> new ArrayList<>())
                .add(doc);
        }
    }

    // Search and return top K document IDs
    public List<Integer> search(String query, int k) {

        String[] queryWords = query.toLowerCase().split("\\s+");

        // Collect candidate documents
        Set<Document> candidates = new HashSet<>();

        for (String word : queryWords) {
            if (invertedIndex.containsKey(word)) {
                candidates.addAll(invertedIndex.get(word));
            }
        }

        // Max-heap based on relevance score
        PriorityQueue<Document> pq = new PriorityQueue<>(
            (a, b) -> {
                double diff = b.getScore(queryWords) - a.getScore(queryWords);
                if (diff == 0) return a.id - b.id; // tie-breaker
                return diff > 0 ? 1 : -1;
            }
        );

        for (Document doc : candidates) {
            if (doc.getScore(queryWords) > 0) {
                pq.offer(doc);
            }
        }

        // Get top K results
        List<Integer> result = new ArrayList<>();
        while (!pq.isEmpty() && k-- > 0) {
            result.add(pq.poll().id);
        }

        return result;
    }
}
