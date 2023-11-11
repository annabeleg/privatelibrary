package cz.cvut.ear.privatelib.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@NamedQueries({
        @NamedQuery(name = "Librarian.findByUsername", query = "SELECT u FROM Librarian u WHERE u.username = :username"),
        @NamedQuery(name = "Librarian.findById", query = "SELECT u FROM Librarian u WHERE u.userId = :userId")
})
public class Librarian extends User {
    /* TO DO LIST:
    public void addBook();
    public void removeBook();
    public void approveReservation();
    public void cancelReservation();
    public void takeBooksFromReservation(); */
    @ManyToMany
    @JoinTable(name = "LIBRARIAN_LOAN",
            joinColumns = @JoinColumn(name = "librarian_id"),
            inverseJoinColumns = @JoinColumn(name = "loan_id"))
    private List<Loan> loans;

    public List<Loan> getLoans() {
        return loans;
    }

    public void setLoans(List<Loan> loans) {
        this.loans = loans;
    }

}
