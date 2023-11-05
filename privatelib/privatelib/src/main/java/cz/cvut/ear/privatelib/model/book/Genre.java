package cz.cvut.ear.privatelib.model.book;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class Genre {
    @Basic(optional = false)
    @Column(nullable = false)
    private String nameOfGenre;
}
