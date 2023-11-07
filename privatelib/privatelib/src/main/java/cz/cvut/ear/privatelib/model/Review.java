package cz.cvut.ear.privatelib.model;

import jakarta.persistence.*;

@Entity
public class Review {
    //userId connection
    //bookId connection
    @Id
    @GeneratedValue
    private Integer reviewId;

    @Basic(optional = false)
    @Column(name ="userId", nullable = false)
    private Integer userId;
    //хз правильньій ли конекшн
    @Basic(optional = false)
    @Column(name ="bookId", nullable = false)
    private Integer bookId;

    @Basic(optional = false)
    @Column(name ="rating", nullable = false)
    private Integer rating;

    @Basic(optional = false)
    @Column(name ="comment", nullable = false)
    private String comment;

    public Integer getReviewId() {
        return reviewId;
    }

    public void setReviewId(Integer reviewId) {
        this.reviewId = reviewId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getBookId() {
        return bookId;
    }

    public void setBookId(Integer bookId) {
        this.bookId = bookId;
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
}
