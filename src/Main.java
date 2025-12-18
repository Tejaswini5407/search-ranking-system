import java.util.*;

public class Main {

    public static void main(String[] args) {

        SearchEngine engine = new SearchEngine();

        // Adding sample documents
        engine.addDocument(new Document(1, "Java DSA is important for interviews"));
        engine.addDocument(new Document(2, "Learn Java for backend development"));
        engine.addDocument(new Document(3, "DSA helps in problem solving"));
        engine.addDocument(new Document(4, "Python and Java are popular languages"));

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter search query: ");
        String query = sc.nextLine();

        System.out.print("Enter top K results: ");
        int k = sc.nextInt();

        List<Integer> results = engine.search(query, k);

        System.out.println("\nTop Search Results:");
        for (int id : results) {
            System.out.println("Document ID: " + id);
        }

        sc.close();
    }
}

