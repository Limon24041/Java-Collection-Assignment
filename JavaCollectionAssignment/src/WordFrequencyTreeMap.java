import java.util.Scanner;
import java.util.TreeMap;

public class WordFrequencyTreeMap {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input a text from the user
        System.out.println("Enter a text:");
        String text = sc.nextLine();

        // Split the text into words using space as delimiter
        String[] words = text.split("\\s+");

        // Create a TreeMap to store word and its frequency
        TreeMap<String, Integer> wordFreq = new TreeMap<>();

        // Count the frequency of each word
        for (String word : words) {
            // Convert word to lowercase to avoid case mismatch
            word = word.toLowerCase();
            if (wordFreq.containsKey(word)) {
                // If word already exists, increase its count
                wordFreq.put(word, wordFreq.get(word) + 1);
            } else {
                // If word is new, initialize count to 1
                wordFreq.put(word, 1);
            }
        }

        // Display the word frequencies (keys are automatically sorted)
        System.out.println("Word Frequencies:");
        for (String key : wordFreq.keySet()) {
            System.out.println(key + " = " + wordFreq.get(key));
        }
    }
}
