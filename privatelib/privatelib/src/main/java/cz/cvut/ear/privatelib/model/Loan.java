package cz.cvut.ear.privatelib.model;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
public class Loan {

    @Id
    @GeneratedValue
    private Integer loanId;

    @OneToMany
    @JoinColumn(name = "loan_id")
    private List<Book> items;

    @ManyToOne
    @JoinColumn(nullable = false)
    private User user;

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
