package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Feedback {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long feedbackId;


    private int rating;
    private String comment;


    @ManyToOne
    private User userId;
     
    @ManyToOne
    private Product productId;

    public Feedback(){}

    
    public Feedback(long feedbackId, int rating, String comment, User userId, Product productId) {
        this.feedbackId = feedbackId;
        this.rating = rating;
        this.comment = comment;
        this.userId = userId;
        this.productId = productId;
    }


    public long getFeedbackId() {
        return feedbackId;
    }


    public void setFeedbackId(long feedbackId) {
        this.feedbackId = feedbackId;
    }


    public int getRating() {
        return rating;
    }


    public void setRating(int rating) {
        this.rating = rating;
    }


    public String getComment() {
        return comment;
    }


    public void setComment(String comment) {
        this.comment = comment;
    }


    public User getUserId() {
        return userId;
    }


    public void setUserId(User userId) {
        this.userId = userId;
    }


    public Product getProductId() {
        return productId;
    }


    public void setProductId(Product productId) {
        this.productId = productId;
    }
    
    
}
