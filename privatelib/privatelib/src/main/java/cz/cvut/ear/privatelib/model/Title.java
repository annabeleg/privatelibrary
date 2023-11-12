package cz.cvut.ear.privatelib.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@NamedQueries({
        @NamedQuery(name = "Title.findAllByGenre", query = "SELECT t FROM Title t WHERE t.genre = :genre AND t.removed = FALSE"),
        @NamedQuery(name = "Title.findByAuthor", query = "SELECT t FROM Title t JOIN t.authors a WHERE a = :author")
})

public class Title { //main class of Books, represent certain book on the website(in app)

    @Id
    @GeneratedValue
    private Integer bookId;

    @Basic(optional = false)
    @Column(nullable = false)
    private String nameOfBook;

    @Basic(optional = false)
    @Column(nullable = false)
    private String descriptionOfBook;

    @Column
    private String ratingOfBook;

    @Column
    private int numberOfItems;

    @Basic(optional = false)
    @Column(nullable = false)
    private int publicationYear;

    @ManyToMany
    @JoinTable(name = "AUTHORS",
            joinColumns = @JoinColumn(name = "book_id"),
            inverseJoinColumns = @JoinColumn(name = "author_id"))
    private List<Author> authors;

    @ManyToOne
    @JoinColumn(name = "genre_id")
    private Genre genre;
    @OneToMany(mappedBy = "book")
    private List<Review> reviews;

    private Boolean removed = false;
    public Title() {}

    public Boolean getRemoved() {
        return removed;
    }

    public void setRemoved(Boolean removed) {
        this.removed = removed;
    }

    public Integer getBookId() {
        return bookId;
    }

    public void setBookId(Integer bookId) {
        this.bookId = bookId;
    }

    public String getNameOfBook() {
        return nameOfBook;
    }

    public void setNameOfBook(String nameOfBook) {
        this.nameOfBook = nameOfBook;
    }

    public String getDescriptionOfBook() {
        return descriptionOfBook;
    }

    public void setDescriptionOfBook(String descriptionOfBook) {
        this.descriptionOfBook = descriptionOfBook;
    }

    public String getRatingOfBook() {
        return ratingOfBook;
    }

    public void setRatingOfBook(String ratingOfBook) {
        this.ratingOfBook = ratingOfBook;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }


    public List<Author> getAuthors() {
        return authors;
    }

    public void setAuthors(List<Author> authors) {
        this.authors = authors;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public int getNumberOfItems() {
        return numberOfItems;
    }

    public void setNumberOfItems(int numberOfItems) {
        this.numberOfItems = numberOfItems;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }
}
