package com.example.webcrawler.crawler;

import com.example.webcrawler.entities.Product;
import com.example.webcrawler.service.ProductService;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;

@Service
public class WebCrawlerController {

    private String url;
    private final ProductService productService;


    public WebCrawlerController(ProductService productService) {
        this.productService = productService;
    }


    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void getArticle(){

        try{
            setUrl("https://search.buyam.co/en/");
            Document document = Jsoup.connect(getUrl()).userAgent("Mozilla/5.0").timeout(200000).get();
            Elements elements = document.getElementsByClass("product-card overflow-hidden");

            for(Element element1 : elements){

                Product product = new Product();
                String href = element1.getElementsByTag("a").attr("href");
                String productId = href.split("/")[3];
                product.setProductID(productId);
                href = href.replace("/en/", "");

                Document doc = Jsoup.connect(getUrl().concat(href)).userAgent("Mozilla/5.0").timeout(20000).get();
                Element element = doc.getElementsByClass("flex flex-col md:flex-row gap-8").first();

                String imgUrl = element.getElementById("mainProductImage").attr("src");
                product.setImgUrl(imgUrl);
                String productName = element.getElementsByTag("h1").first().text();
                product.setProductName(productName);
                double productPrice = Double.parseDouble(element
                        .getElementsByClass("text-xl text-red-500 font-semibold")
                        .first()
                        .text()
                        .split(" ")[1]
                        .replace(",", ""));
                product.setProductPrice(productPrice);
                String[] viewsTime = element.getElementsByClass("text-sm font-semibold text-gray-500").first().text().split("-");
                int views = Integer.parseInt(viewsTime[0].trim().split(" ")[0]);
                product.setViews(views);
                String time = viewsTime[1].trim();
                product.setTime(time);
                String vendorName = element.getElementById("vendor-name").text();
                product.setVendorName(vendorName);
                double productRating = Double.parseDouble(element.getElementsByClass("ml-1").first().text());
                product.setProductRating(productRating);
                String location = element.getElementsByClass("font-semibold hover:underline").first().text();
                product.setLocation(location);
                String description = element.getElementsByClass("text-gray-700").first().text();
                product.setDescription(description);
                product.setCrawledAt(LocalDateTime.now());

                productService.saveProduct(product);

//                System.out.println(productId);

            }

        } catch (IOException e) {
            System.out.println("Crawler error: " + e.getMessage());
        }
    }
}
