package cz.cvut.ear.privatelib.model;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

import java.util.List;

@Entity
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
