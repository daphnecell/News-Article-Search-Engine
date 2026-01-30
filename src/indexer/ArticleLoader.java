package indexer;

import models.Article;

import java.io.BufferedReader;
import java.io.FileReader;

import java.util.ArrayList;
import java.util.List;

public class ArticleLoader {

    public static List<Article> loadArticles(String csvPath) {
        List<Article> articles = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(csvPath))) {

            String header = br.readLine();
            if (header == null) return articles;

            StringBuilder sb = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null) {

                sb.append(line).append("\n");

                if (isRecordComplete(sb.toString())) {

                    String record = sb.toString();
                    sb.setLength(0);

                    String[] parts = record.split(",(?=([^\"]*\"[^\"]*\")*[^\"]*$)");

                    if (parts.length < 11) continue;

                    String id = trim(parts[0]);
                    String author = trim(parts[1]);
                    String date = trim(parts[2]);
                    String category = trim(parts[3]);
                    String section = trim(parts[4]);
                    String url = trim(parts[5]);
                    String headline = trim(parts[6]);
                    String desc = trim(parts[7]);
                    String keywords = trim(parts[8]);
                    String second = trim(parts[9]);
                    String text = trim(parts[10]);

                    articles.add(new Article(id, author, date, category, section, url,
                            headline, desc, keywords, second, text));
                }
            }

        } catch (Exception e) { e.printStackTrace(); }

        return articles;
    }

    private static boolean isRecordComplete(String s) {
        int count = 0;
        for (char c : s.toCharArray()) {
            if (c == '"') count++;
        }
        return count % 2 == 0;
    }

    private static String trim(String s) {
        return s.replaceAll("^\"|\"$", "").trim();
    }

}
