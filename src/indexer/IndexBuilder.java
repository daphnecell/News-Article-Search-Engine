package indexer;

import hashtable.HashTable;
import models.Article;
import models.WordEntry;

import java.util.List;

import static hashtable.HashTable.LP;
import static hashtable.HashTable.SSF;
import static indexer.TextProcessor.extractWords;

public class IndexBuilder {


public HashTable<String, Article> idArticleTable;
public HashTable<String, WordEntry> IndexMap;



    public IndexBuilder(int capacityForIndexMap, int hashMethod, int collisionMethod, double loadFactor) {
        this.IndexMap = new HashTable<>(capacityForIndexMap, hashMethod, collisionMethod, loadFactor);
        this.idArticleTable = new HashTable<>(capacityForIndexMap, hashMethod, collisionMethod, loadFactor);
    }



    public void loadIndexMap(List<Article> articles){

        for (Article a : articles) {

            List<String> words = extractWords(a.getArticleText());

            //freqMap
            HashTable<String, Integer> freqMap = new HashTable<>(101, SSF, LP, 0.75);

            for (String w : words) {
                Integer old = freqMap.getValue(w);
                if (old == null) old = 0;
                freqMap.add(w, old + 1);
            }

            //IndexMap'e aktarma
            for (String w : words) {

                WordEntry entry = IndexMap.getValue(w);

                if (entry == null) {
                    entry = new WordEntry(w);
                    IndexMap.add(w, entry);
                }

                int freq = freqMap.getValue(w);
                entry.addArticleFrequency(a.getId(), freq);
            }

        }

    }


    public void loadidArticleTable(List<Article> articles){
        for (Article a : articles) {
            idArticleTable.add(a.getId(), a);
        }
    }


}


















