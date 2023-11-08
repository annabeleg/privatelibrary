package cz.cvut.ear.privatelib.model;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
public class Loan {
    @Id
    @GeneratedValue
    private Integer loanId;

    //userId connection
    //list of Books
    @OneToMany(cascade = CascadeType.MERGE)
    @JoinColumn(name = "loanId")
    private List<Book> books;
    @ManyToMany(mappedBy = "loans")
    private List<Librarian> librarians;
    @Basic(optional = false)
    private Date dueDate;

    private Boolean returned = false;
    private Boolean overDue = false;
    private int days;

    public Integer getLoanId() {
        return loanId;
    }

    public void setLoanId(Integer loanId) {
        this.loanId = loanId;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public List<Librarian> getLibrarians() {
        return librarians;
    }

    public void setLibrarians(List<Librarian> librarians) {
        this.librarians = librarians;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public Boolean getReturned() {
        return returned;
    }

    public void setReturned(Boolean returned) {
        this.returned = returned;
    }

    public Boolean getOverDue() {
        return overDue;
    }

    public void setOverDue(Boolean overDue) {
        this.overDue = overDue;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }
}
