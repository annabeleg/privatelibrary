package cz.cvut.ear.privatelib.model;

import jakarta.persistence.*;

import java.util.List;


@Entity
public class Book extends Title {

    private Boolean reserved = false;

    private Boolean physicallytaken = false;

    @ManyToMany
    @JoinTable(name = "book_genre")
    private List<Genre> genries;

    @ManyToMany
    @JoinTable(name = "book_author")
    private List<Author> author;




}
