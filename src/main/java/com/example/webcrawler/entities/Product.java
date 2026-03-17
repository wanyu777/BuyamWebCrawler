package com.example.webcrawler.entities;

import com.mysql.cj.protocol.ColumnDefinition;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name="PRODUCT")
public class Product {

    public Product(){

    }

    @Id
    private String productID;

    private String productName;
    private String imgUrl;
    private String vendorName;
    private String location;

    @Column(columnDefinition="TEXT")
    private String description;

    private String time;
    private double productPrice;
    private double productRating;
    private int views;
    private LocalDateTime crawledAt;

    public Product(String productID, String productName, String imgUrl, String vendorName, String location, String description, String time, double productPrice, double productRating, int views, LocalDateTime crawleddAt) {
        this.productID = productID;
        this.productName = productName;
        this.imgUrl = imgUrl;
        this.vendorName = vendorName;
        this.location = location;
        this.description = description;
        this.time = time;
        this.productPrice = productPrice;
        this.productRating = productRating;
        this.views = views;
        this.crawledAt = crawleddAt;
    }

    public String getProductID() {
        return productID;
    }

    public void setProductID(String productID) {
        this.productID = productID;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public double getProductRating() {
        return productRating;
    }

    public void setProductRating(double productRating) {
        this.productRating = productRating;
    }

    public int getViews() {
        return views;
    }

    public void setViews(int views) {
        this.views = views;
    }

    public LocalDateTime getCrawledAt() {
        return crawledAt;
    }

    public void setCrawledAt(LocalDateTime createdAt) {
        this.crawledAt = createdAt;
    }
}
