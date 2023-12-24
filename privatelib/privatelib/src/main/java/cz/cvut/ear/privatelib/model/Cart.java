package cz.cvut.ear.privatelib.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Cart {

    @Id
    @GeneratedValue
    private Integer cartId;


    @OneToMany(cascade = CascadeType.MERGE, orphanRemoval = true)
    @JoinColumn(name = "cart_id")
    private List<Book> items;


    @JsonIgnore
    @OneToOne(mappedBy = "cart", optional = false)
    private User owner;

    //GETTERS AND SETTERS
    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }
    //*********************************************
}
