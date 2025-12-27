package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Rating {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long ratingId;

    private int score;
    @ManyToOne
    private User userId;
    @ManyToOne
    private Product productId;

    public Rating(){}

    public Rating(Long ratingId, int score, User userId) {
        this.ratingId = ratingId;
        this.score = score;
        this.userId = userId;
    }
   
public Long getRatingId() {
    return ratingId;
}
public void setRatingId(Long ratingId) {
    this.ratingId = ratingId;
}
public int getScore() {
    return score;
}
public void setScore(int score) {
    this.score = score;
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
