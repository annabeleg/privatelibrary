package cz.cvut.ear.privatelib.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@NamedQueries({
        @NamedQuery(name = "Librarian.findByUsername", query = "SELECT u FROM Librarian u WHERE u.username = :username")
        //@NamedQuery(name = "Librarian.findById", query = "SELECT u FROM Librarian u WHERE u.userId = :userId")
})
public class Librarian extends User {
    /* TO DO LIST:
    public void addBook();
    public void removeBook();
    public void approveThatUserTookBooks();
    public void approveReservation(); ????????????????? надо ли это? это же система делает сама
    public void cancelReservation(); ????????????????? надо ли это? это же система делает сама
    public void takeBooksFromReservation(); ?????????????????
        */
    /*@ManyToMany
    @JoinTable(name = "LIBRARIAN_LOAN",
            joinColumns = @JoinColumn(name = "librarian_id"),
            inverseJoinColumns = @JoinColumn(name = "loan_id"))
    private List<Loan> loans; */


}
