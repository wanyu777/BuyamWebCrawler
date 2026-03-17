package com.example.webcrawler;

import com.example.webcrawler.crawler.WebCrawlerController;
import com.example.webcrawler.entities.Product;
import com.example.webcrawler.scheduler.Scheduler;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class WebcrawlerApplication {

	public static void main(String[] args) {

		SpringApplication.run(WebcrawlerApplication.class, args);

	}

}
