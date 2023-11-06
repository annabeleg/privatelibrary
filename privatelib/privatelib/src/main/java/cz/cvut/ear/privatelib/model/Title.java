package cz.cvut.ear.privatelib.model;

import jakarta.persistence.*;

@Entity
public abstract class Title { //main class of Books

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

    @Basic(optional = false)
    @Column(nullable = false)
    private int publicationYear;

    private Boolean loaned = false;
}
