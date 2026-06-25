package com.huixin.taskmanager.controller;

import com.huixin.taskmanager.dto.NewsArticle;
import com.huixin.taskmanager.service.NewsService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/news")
public class NewsController {
    private final NewsService newsService;

    public NewsController(NewsService newsService) {
        this.newsService = newsService;
    }

    @GetMapping
    public List<NewsArticle> list(@RequestParam(required = false) String keyword) {
        return newsService.search(keyword);
    }
}
