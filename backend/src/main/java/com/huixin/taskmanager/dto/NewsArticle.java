package com.huixin.taskmanager.dto;

public class NewsArticle {
    private String title;
    private String link;
    private String summary;
    private String source;
    private String publishedAt;

    public NewsArticle() {
    }

    public NewsArticle(String title, String link, String summary, String source, String publishedAt) {
        this.title = title;
        this.link = link;
        this.summary = summary;
        this.source = source;
        this.publishedAt = publishedAt;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
    public String getPublishedAt() { return publishedAt; }
    public void setPublishedAt(String publishedAt) { this.publishedAt = publishedAt; }
}
