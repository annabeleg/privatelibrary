package model.book;

import jakarta.persistence.*;

import java.util.Date;

@Entity
public class Reservation {

    @Id
    @GeneratedValue
    private Integer reservationId;
    private Boolean approved = false;
    //userId connection
    //list of books
}
