package cz.cvut.ear.privatelib.model.book;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Reservation {

    @Id
    @GeneratedValue
    private Integer reservationId;
    private Boolean approved = false;
    //userId connection
    //list of books
}
