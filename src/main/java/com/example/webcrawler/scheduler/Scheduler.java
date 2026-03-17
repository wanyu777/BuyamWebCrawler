package com.example.webcrawler.scheduler;

import com.example.webcrawler.crawler.WebCrawlerController;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class Scheduler {

    private final WebCrawlerController webCrawlerController;

    public Scheduler(WebCrawlerController webCrawlerController) {
        this.webCrawlerController = webCrawlerController;
    }

    @Scheduled(fixedRate = 600000)
    public void runCrawler() {

        System.out.println("Running Buyam crawler...");

        webCrawlerController.getArticle();
    }
}
