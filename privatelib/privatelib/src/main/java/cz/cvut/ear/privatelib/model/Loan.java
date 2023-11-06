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

    @Basic(optional = false)
    private Date dueDate;

    private Boolean returned = false;
    private Boolean overDue = false;
    private int days;
}
