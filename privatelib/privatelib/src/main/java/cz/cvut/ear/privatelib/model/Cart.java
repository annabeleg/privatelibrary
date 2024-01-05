package cz.cvut.ear.privatelib.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.*;
import javax.persistence.Entity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

@Entity
//RESERVATION CART
public class    Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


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

    /**
     * adding book item to the Reservation Cart
     * @param book book to add to reservation cart
     */
    public void addBookToReservationCart(Book book) {
        Objects.requireNonNull(book);
        if(items.isEmpty()) {
            this.items = new ArrayList<>();
        }
        boolean bookFound = false;
        for (Book cartBook : items) {
            if(cartBook.getTitle().getId().equals(book.getTitle().getId())) {
                book.getTitle().setNumberOfFreeItems(book.getTitle().getNumberOfFreeItems() - 1);
                bookFound = true;
                break;
            }
        }
        if (!bookFound) {
            //book.setNumberOfItems(1);
            items.add(book);
        }
    }

    /**
     * remove book item from the Reservation Cart
     * @param book
     */
    public void removeBookFromReservationCart(Book book) {
        Objects.requireNonNull(book);
        for (Iterator<Book> iterator = items.iterator(); iterator.hasNext(); ) {
            Book cartBook = iterator.next();
            if (cartBook.getTitle().getId().equals(book.getTitle().getId())) {
                iterator.remove();
                break;
            }
        }
    }

}
