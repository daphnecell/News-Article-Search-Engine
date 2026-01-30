package performance;

import indexer.IndexBuilder;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import hashtable.HashTable;
import indexer.ArticleLoader;
import models.Article;
import models.WordEntry;

public class PerformanceTester {

    public static class Result {
        public final long collisionCount;
        public final long indexingTime_Ns;
        public final double avgSearchTime_Ns;

        public Result(long collisionCount, long indexingTime_Ns, double avgSearchTime_Ns) {
            this.collisionCount = collisionCount;
            this.indexingTime_Ns = indexingTime_Ns;
            this.avgSearchTime_Ns = avgSearchTime_Ns;
        }
    }

    public static Result runSingleTest(String articlesPath,
                                       String searchPath,
                                       double loadFactor,
                                       int hashMethod,
                                       int collisionMethod) {

        List<Article> articles = ArticleLoader.loadArticles(articlesPath);

        IndexBuilder builder = new IndexBuilder(
                10007,
                hashMethod,
                collisionMethod,
                loadFactor
        );

        long t1 = System.nanoTime();

        builder.loadIndexMap(articles);
        builder.loadidArticleTable(articles);

        long t2 = System.nanoTime();

        long indexingTime = t2 - t1;

        long collisionCount = builder.IndexMap.getCollisions();

        double avgSearchTime = runSearchTest(builder.IndexMap, searchPath);

        return new Result(collisionCount, indexingTime, avgSearchTime);
    }


    public static double runSearchTest(HashTable<String, WordEntry> indexMap,
                                       String searchFilePath) {
        List<String> words;
        try {
            words = Files.readAllLines(Paths.get(searchFilePath));
        } catch (IOException e) {
            System.err.println("Could not read search file: " + e.getMessage());
            return 0.0;
        }

        long totalTime_Ns = 0;
        int count = 0;

        for (String raw : words) {
            if (raw == null || raw.isEmpty()) continue;

            String key = raw.trim().toLowerCase();

            long t1 = System.nanoTime();
            indexMap.getValue(key);
            long t2 = System.nanoTime();

            totalTime_Ns += (t2 - t1);
            count++;
        }

        if (count == 0) return 0.0;

        return (double) totalTime_Ns / count;
    }

}