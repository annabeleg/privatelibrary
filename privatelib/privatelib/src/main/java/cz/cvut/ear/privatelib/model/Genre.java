package cz.cvut.ear.privatelib.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Genre {

    @Id
    @GeneratedValue
    private Integer genreId;

    @Basic(optional = false)
    @Column(nullable = false)
    private String nameOfGenre;

    public String getNameOfGenre() {
        return nameOfGenre;
    }

    public void setNameOfGenre(String nameOfGenre) {
        this.nameOfGenre = nameOfGenre;
    }

    public Integer getGenreId() {
        return genreId;
    }

    public void setGenreId(Integer genreId) {
        this.genreId = genreId;
    }

    @OneToMany(mappedBy = "genre")
    private List<Title> books;

    public List<Title> getBooks() {
        return books;
    }

    public void setBooks(List<Title> books) {
        this.books = books;
    }
}
