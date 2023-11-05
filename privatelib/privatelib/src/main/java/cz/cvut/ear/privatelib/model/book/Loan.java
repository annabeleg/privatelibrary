package cz.cvut.ear.privatelib.model.book;

import jakarta.persistence.Basic;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.util.Date;

@Entity
public class Loan {
    @Id
    @GeneratedValue
    private Integer loanId;

    //userId connection
    //list of Books

    @Basic(optional = false)
    private Date dueDate;

    private Boolean returned = false;
    private Boolean overDue = false;
    private int days;
}
