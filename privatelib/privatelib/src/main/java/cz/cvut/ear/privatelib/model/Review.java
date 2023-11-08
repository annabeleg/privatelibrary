package cz.cvut.ear.privatelib.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Review {
    //userId connection
    @Id
    @GeneratedValue
    private Integer reviewId;

    @Basic(optional = false)
    @Column(name ="rating", nullable = false)
    private Integer rating;

    @Basic(optional = false)
    @Column(name ="comment", nullable = false)
    private String comment;

    @ManyToMany(mappedBy = "reviews")
    private List<Title> books;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;


    public List<Title> getBooks() {
        return books;
    }

    public void setBooks(List<Title> books) {
        this.books = books;
    }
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
