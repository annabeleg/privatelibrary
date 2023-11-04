package model.roles;

import jakarta.persistence.Entity;

@Entity
public class Librarian extends User {
    public void addBook();
    public void removeBook();
    public void approveReservation();
    public void cancelReservation();
    public void takeBooksFromReservation();

}
