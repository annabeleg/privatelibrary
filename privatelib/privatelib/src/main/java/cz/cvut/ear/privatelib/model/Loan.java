package cz.cvut.ear.privatelib.model;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@Entity
public class Loan {

    @Id
    @GeneratedValue
    private Integer id;

    @OneToMany
    @JoinColumn(name = "loan_id")
    private List<Book> items;

    @ManyToOne
    @JoinColumn(nullable = false)
    private User customer;

    @Basic(optional = false)
    private Date dueDate;

    private Boolean returned = false;
    private Boolean overDue = false;
    private int days;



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
