package cz.cvut.ear.privatelib.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Entity
public class Reservation {

    //**
    @Id
    @GeneratedValue
    private Integer reservationId;

    //@Column
    private Boolean approved = false;
    private Boolean closedBecauseUserTookTheBook = false; //??

    //**
    @OneToMany(cascade = CascadeType.PERSIST, orphanRemoval = true)
    @JoinColumn(name = "reservation_id")
    private List<Book> items;


    //**
    @ManyToOne
    @JoinColumn(nullable = false)
    private User customer;


    public Integer getReservationId() {
        return reservationId;
    }

    public void setReservationId(Integer reservationId) {
        this.reservationId = reservationId;
    }
    public Boolean getApproved() {
        return approved;
    }

    public void setApproved(Boolean approved) {
        this.approved = approved;
    }


}
