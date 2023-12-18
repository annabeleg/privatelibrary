package cz.cvut.ear.privatelib.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.hibernate.annotations.AnyDiscriminator;

import java.time.Year;
import java.util.List;

@Entity
@NamedQueries({
        @NamedQuery(name = "Title.findAllByGenre", query = "SELECT t FROM Title t WHERE t.genre = :genre AND t.removed = FALSE"),
        @NamedQuery(name = "Title.findByAuthor", query = "SELECT t FROM Title t JOIN t.authors a WHERE a = :author")
})

public class Title { //main class of Books, represent certain book on the website(in app)

    //**
    @Id
    @GeneratedValue
    private Integer titleId;

    //**
    @Basic(optional = false)
    @Column(nullable = false)
    private String nameOfBook;

    //**
    @Column(nullable = false)
    private String publishier;

    //**
    @Basic(optional = false)
    @Column(nullable = false)
    private String descriptionOfBook;

    //**
    @Min(1)
    @Max(5)
    private Integer ratingOfBook;


    //**
    @Basic(optional = false)
    @Column(nullable = false)
    private Integer numberOfItems;

    //**
    @Basic(optional = false)
    @Column(nullable = false)
    @Min(1000)
    @Max(2023)
    private Integer publicationYear;

    //**
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "title_author")
    private List<Author> authors;

    //** Genre connection
    @ManyToOne
    @JoinColumn(nullable = false)
    private Genre genre;


    private Boolean removed = false; //омг, я не помню, для чего это
    public Title() {}

    public Boolean getRemoved() {
        return removed;
    }

    public void setRemoved(Boolean removed) {
        this.removed = removed;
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
