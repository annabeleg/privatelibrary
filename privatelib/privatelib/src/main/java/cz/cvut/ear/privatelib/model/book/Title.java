package cz.cvut.ear.privatelib.model.book;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class Title {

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
}
