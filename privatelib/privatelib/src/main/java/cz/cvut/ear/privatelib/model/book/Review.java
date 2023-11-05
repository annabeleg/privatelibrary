package cz.cvut.ear.privatelib.model.book;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Review {
    //userId connection
    //bookId connection
    @Id
    @GeneratedValue
    private Integer reviewId;
}
