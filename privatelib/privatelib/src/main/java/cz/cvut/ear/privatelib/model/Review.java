package cz.cvut.ear.privatelib.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import java.util.List;

@Entity
public class Review {

    //**
    @Id
    @GeneratedValue
    private Integer reviewId;

    //**
    @Basic(optional = false)
    @Column(nullable = false)
    @Min(1)
    @Max(5)
    private Integer rating;

    //**
    @Column(columnDefinition = "TEXT")
    private String comment;


    //**
    @ManyToOne
    @JoinColumn(nullable = false)
    private Title title;

    //**
    @ManyToOne
    @JoinColumn(nullable = false)
    private User user;


    public Integer getReviewId() {
        return reviewId;
    }

    public void setReviewId(Integer reviewId) {
        this.reviewId = reviewId;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

}
