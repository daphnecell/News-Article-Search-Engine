package indexer;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.*;

public class TextProcessor {

    static List<String> stopWords;

    static {
        stopWords = loadStopWords("data/stop_words_en.txt");
    }

    private static final String DELIMITERS =
            "[\\s\\d.,!?;:'\"()\\[\\]{}<>/+*&%=#£$€@^~|`-]+";

    public static List<String> extractWords(String text) {
        List<String> words = new ArrayList<>();

        String[] tokens = text.toLowerCase().split(DELIMITERS);

        for (String token : tokens) {
            token = token.trim();

            if (token.isEmpty()) continue;
            if (token.length() < 2) continue;
            if (!token.matches("[a-z]+")) continue;
            if (stopWords.contains(token)) continue;

            words.add(token);
        }
        return words;
    }

    private static List<String> loadStopWords(String filePath) {
        List<String> stopWords = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim().toLowerCase();
                if (!line.isEmpty()) {
                    stopWords.add(line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return stopWords;
    }
}
