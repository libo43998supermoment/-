package com.huixin.taskmanager.service;

import com.huixin.taskmanager.dto.NewsArticle;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javax.xml.parsers.DocumentBuilderFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

@Service
public class NewsService {
    private final List<String> feeds;

    public NewsService(@Value("${app.news.feeds}") List<String> feeds) {
        this.feeds = feeds;
    }

    public List<NewsArticle> search(String keyword) {
        List<NewsArticle> articles = new ArrayList<>();
        for (String feed : feeds) {
            articles.addAll(readFeed(feed, keyword));
            if (articles.size() >= 12) {
                break;
            }
        }
        if (articles.isEmpty()) {
            return fallback(keyword);
        }
        return articles.subList(0, Math.min(12, articles.size()));
    }

    private List<NewsArticle> readFeed(String feed, String keyword) {
        List<NewsArticle> articles = new ArrayList<>();
        try (InputStream in = new URL(feed).openStream()) {
            Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(in);
            doc.getDocumentElement().normalize();
            NodeList items = doc.getElementsByTagName("item");
            if (items.getLength() == 0) {
                items = doc.getElementsByTagName("entry");
            }
            for (int i = 0; i < items.getLength(); i++) {
                Element item = (Element) items.item(i);
                NewsArticle article = fromElement(item, feed);
                if (matches(article, keyword)) {
                    articles.add(article);
                }
            }
        } catch (Exception ignored) {
            return articles;
        }
        return articles;
    }

    private NewsArticle fromElement(Element item, String source) {
        String title = text(item, "title");
        String link = text(item, "link");
        if (link.isEmpty()) {
            NodeList links = item.getElementsByTagName("link");
            if (links.getLength() > 0) {
                link = ((Element) links.item(0)).getAttribute("href");
            }
        }
        String summary = firstNonEmpty(text(item, "description"), text(item, "summary"), text(item, "content"));
        String published = firstNonEmpty(text(item, "pubDate"), text(item, "published"), text(item, "updated"));
        return new NewsArticle(title, link, stripHtml(summary), source, published);
    }

    private boolean matches(NewsArticle article, String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return true;
        }
        String needle = keyword.toLowerCase(Locale.ROOT);
        return article.getTitle().toLowerCase(Locale.ROOT).contains(needle)
                || article.getSummary().toLowerCase(Locale.ROOT).contains(needle);
    }

    private String text(Element element, String tagName) {
        NodeList nodes = element.getElementsByTagName(tagName);
        if (nodes.getLength() == 0 || nodes.item(0).getTextContent() == null) {
            return "";
        }
        return nodes.item(0).getTextContent().trim();
    }

    private String firstNonEmpty(String... values) {
        return Arrays.stream(values).filter(v -> v != null && !v.trim().isEmpty()).findFirst().orElse("");
    }

    private String stripHtml(String value) {
        return value == null ? "" : value.replaceAll("<[^>]+>", "").replaceAll("\\s+", " ").trim();
    }

    private List<NewsArticle> fallback(String keyword) {
        String topic = keyword == null || keyword.trim().isEmpty() ? "Spring Boot" : keyword.trim();
        return Arrays.asList(
                new NewsArticle(topic + " engineering checklist", "https://spring.io/projects/spring-boot", "Network feed is unavailable. This fallback keeps the MVP usable and shows where live articles will appear.", "fallback", "local"),
                new NewsArticle("Vue3 Composition API task board patterns", "https://vuejs.org/guide/introduction.html", "Use composables, reactive filters and componentized dialogs for maintainable task pages.", "fallback", "local")
        );
    }
}
