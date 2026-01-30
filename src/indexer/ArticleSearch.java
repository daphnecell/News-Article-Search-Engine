package indexer;

import hashtable.HashTable;
import models.Article;
import models.WordEntry;

import java.util.ArrayList;
import java.util.List;

import static indexer.TextProcessor.extractWords;

public class ArticleSearch {


    public Article searchByID(HashTable<String, Article> idArticleTable, String id) {
        displayArticle(idArticleTable.getValue(id));
        return idArticleTable.getValue(id);
    }

    public static List<Article> searchByText(HashTable<String, WordEntry> IndexMap, String searchInput, HashTable<String, Article> idArticleTable){

        List<Article> FiveRelevantArticle = new ArrayList<>();
        List<String> searchWordsList = extractWords(searchInput);

        HashTable<String,Integer> scoreTable = new HashTable<>(503,HashTable.PAF, HashTable.DH,0.5);


        for (String word : searchWordsList) {

            WordEntry entry = IndexMap.getValue(word);
            if (entry == null) continue;

            HashTable<String, Integer> freqTable = entry.getArticleFreqs();

            for (String articleId : freqTable.getKeyList()) {

                int freq = freqTable.getValue(articleId);
                Integer oldScore = scoreTable.getValue(articleId);

                if (oldScore == null) oldScore = 0;

                scoreTable.add(articleId, oldScore + freq);
            }
        }

        List<String> ids = scoreTable.getKeyList();

        ids.sort((a, b) -> scoreTable.getValue(b) - scoreTable.getValue(a));

        List<String> top5Ids = ids.subList(0, Math.min(5, ids.size()));

        for (String id : top5Ids) {
            FiveRelevantArticle.add(idArticleTable.getValue(id));
        }

        displayFiveRelevantArticle(FiveRelevantArticle);
        return FiveRelevantArticle;
    }

    public static void displayFiveRelevantArticle(List<Article> list){

        for (Article article : list){

            System.out.println();
            System.out.println("ID: " + article.getId());
            System.out.println("Author: " + article.getAuthor());
            System.out.println("Headline: " + article.getHeadline());
        }
    }

    public static void displayArticle(Article article){

        System.out.println("ID: " + article.getId());
        System.out.println("Author: " + article.getAuthor());
        System.out.println("Date Published: " + article.getDatePublished());
        System.out.println("Category: " + article.getCategory());
        System.out.println("Section: " + article.getSection());
        System.out.println("URL: " + article.getURL());
        System.out.println("Headline: " + article.getHeadline());
        System.out.println("Description: " + article.getDescription());
        System.out.println("Keywords: " + article.getKeywords());
        System.out.println("Second Headline: " + article.getSecondHeadline());
        System.out.println("Article Text: ");
        System.out.println(article.getArticleText());
    }

}