import hashtable.HashTable;
import indexer.ArticleLoader;
import indexer.ArticleSearch;
import indexer.IndexBuilder;
import models.Article;
import performance.PerformanceTester;
import performance.PerformanceTester.Result;

import java.util.List;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        String articlesPath = "data/CNN_Articels_1000.csv";
        String searchPath   = "data/search.txt";

        Scanner scanner = new Scanner(System.in);

        System.out.println("----------------------------------------");
        System.out.println("WELCOME TO NEWS ARTICLES SEARCH ENGINE! ");
        System.out.println("----------------------------------------");
        System.out.println();
        System.out.println("Loading articles...");

        List<Article> articles = ArticleLoader.loadArticles(articlesPath);
        System.out.println("Parsed articles: " + articles.size());
        System.out.println();


        IndexBuilder builder = new IndexBuilder(
                10007,
                HashTable.PAF,
                HashTable.DH,
                0.5
        );

        System.out.println("Indexing articles... (Please wait)");
        builder.loadIndexMap(articles);
        builder.loadidArticleTable(articles);

        ArticleSearch searcher = new ArticleSearch();

        System.out.println("----------------------------------------");
        System.out.println("Operations: ");
        System.out.println("1- Search an article by ID");
        System.out.println("2- Search an article by text");
        System.out.println("3- Performance test");
        System.out.println();
        System.out.print("Enter operation: ");

        String operation = scanner.nextLine();
        System.out.println("----------------------------------------");

        if (operation.equals("1")) {
            System.out.print("Search ID: ");
            String id = scanner.nextLine();
            System.out.println();
            searcher.searchByID(builder.idArticleTable, id);
        }

        else if (operation.equals("2")) {
            System.out.print("Search text: ");
            String text = scanner.nextLine();
            System.out.println();
            searcher.searchByText(builder.IndexMap, text, builder.idArticleTable);
        }

        else if (operation.equals("3")) {
            System.out.println("Running performance tests...");
            System.out.println();

            double[] loadFactors = {0.5, 0.8};
            int[] hashMethods = {HashTable.SSF, HashTable.PAF};
            int[] collisionMethods = {HashTable.LP, HashTable.DH};

            System.out.printf("%-8s %-4s %-3s %-15s %-18s %-18s%n",
                    "α", "h()", "Col", "Collisions", "IndexTime(ms)", "AvgSearch(µs)");

            for (double lf : loadFactors) {
                for (int h : hashMethods) {
                    for (int c : collisionMethods) {

                        Result r = PerformanceTester.runSingleTest(
                                articlesPath, searchPath, lf, h, c
                        );

                        String alphaStr = (int)(lf * 100) + "%";
                        String hashName = (h == HashTable.SSF) ? "SSF" : "PAF";
                        String colName  = (c == HashTable.LP) ? "LP"  : "DH";

                        double indexing_Ms   = r.indexingTime_Ns / 1_000_000.0;
                        double avgSearch_Us  = r.avgSearchTime_Ns / 1_000.0;

                        System.out.printf("%-8s %-4s %-3s %-15d %-18.3f %-18.3f%n",
                                alphaStr, hashName, colName,
                                r.collisionCount,
                                indexing_Ms,
                                avgSearch_Us
                        );
                    }
                }
            }
        }

        scanner.close();
    }
}