package cz.cvut.ear.privatelib.model;

import jakarta.persistence.*;

@Entity
public class Review {
    //userId connection
    //bookId connection
    @Id
    @GeneratedValue
    private Integer reviewId;

    //хз правильньій ли конекшн
    @OneToOne
    @JoinTable(name = "user")
    private User user;

    //хз правильньій ли конекшн
    @OneToOne
    @JoinTable(name = "book")
    private Book book;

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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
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
