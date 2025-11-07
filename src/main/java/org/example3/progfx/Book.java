package org.example3.progfx;

import java.math.BigDecimal;

public class Book {
    private int bookId;
    private String title;
    private int publisherId;
    private String category;
    private String bookType;
    private BigDecimal originalPrice;
    private boolean available;
    
    public Book() {}
    
    public Book(int bookId, String title, int publisherId, String category, 
                String bookType, BigDecimal originalPrice, boolean available) {
        this.bookId = bookId;
        this.title = title;
        this.publisherId = publisherId;
        this.category = category;
        this.bookType = bookType;
        this.originalPrice = originalPrice;
        this.available = available;
    }
    
    // Getters and Setters
    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public int getPublisherId() { return publisherId; }
    public void setPublisherId(int publisherId) { this.publisherId = publisherId; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public String getBookType() { return bookType; }
    public void setBookType(String bookType) { this.bookType = bookType; }
    
    public BigDecimal getOriginalPrice() { return originalPrice; }
    public void setOriginalPrice(BigDecimal originalPrice) { this.originalPrice = originalPrice; }
    
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}