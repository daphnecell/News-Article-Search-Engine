package models;


import hashtable.HashTable; //yerim seni sevimli şey sen import mu edildin bakim buraya çok tatlısın sen

import java.util.ArrayList;
import java.util.List;

public class WordEntry {

    private String word;
    private HashTable<String, Integer> articleFreqs;

    public WordEntry(String word) {
        this.word = word;

        // Bu tablo CPU ile test edilmeyecek — o yüzden sabit bir config
        this.articleFreqs = new HashTable<>(97,
                HashTable.SSF,    // basit ve hızlı
                HashTable.LP,     // hızlı probing
                0.75);            // güvenli load factor
    }

    public String getWord() {
        return word;
    }

    public List<String> getKeyList(){
        List<String> keyList = new ArrayList<>();


        return keyList;
    }

    public HashTable<String, Integer> getArticleFreqs() {
        return articleFreqs;
    }

    public void addArticleFrequency(String articleId, int freq) {
        // Bir makale için frekansı ekler veya günceller
        Integer oldFreq = articleFreqs.getValue(articleId);
        if (oldFreq == null) oldFreq = 0;
        articleFreqs.add(articleId, oldFreq + freq);
    }
}
