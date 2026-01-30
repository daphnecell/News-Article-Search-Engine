package models;

public class Article {

    private String id;
    private String author;
    private String datePublished;
    private String category;
    private String section;
    private String URL;
    private String headline;
    private String description;
    private String keywords;
    private String secondHeadline;
    private String articleText;


    public Article(String id, String author, String datePublished, String category, String section,
                   String URL, String headline, String description, String keywords,
                   String secondHeadline, String articleText) {

        this.id = id;
        this.author = author;
        this.datePublished = datePublished;
        this.category = category;
        this.section = section;
        this.URL = URL;
        this.headline = headline;
        this.description = description;
        this.keywords = keywords;
        this.secondHeadline = secondHeadline;
        this.articleText = articleText;
    }

    public String getId() {return id;}
    public String getHeadline() {return headline;}
    public String getAuthor() {return author;}
    public String getDatePublished() {return datePublished;}
    public String getCategory() {return category;}
    public String getSection() {return section;}
    public String getURL() {return URL;}
    public String getDescription() {return description;}
    public String getKeywords() {return keywords;}
    public String getSecondHeadline() {return secondHeadline;}
    public String getArticleText() {return articleText;}

}