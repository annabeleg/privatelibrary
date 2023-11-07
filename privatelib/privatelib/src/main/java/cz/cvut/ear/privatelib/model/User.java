package cz.cvut.ear.privatelib.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.springframework.security.crypto.password.PasswordEncoder;

@Entity
@Table(name = "LIBRARY_USER")
@NamedQueries({
        @NamedQuery(name = "User.findByUsername", query = "SELECT u FROM User u WHERE u.username = :username"),
        @NamedQuery(name = "User.findById", query = "SELECT u FROM User u WHERE u.userId = :userId")
})
public class User {
    @Id
    @GeneratedValue
    private Integer userId;

    @Basic(optional = false)
    @Column(name ="username", nullable = false, unique = true)
    private String username;

    @Basic(optional = false)
    @Column(name ="password", nullable = false)
    private String password;

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }



    public void register(){}

    public void login(){}

    public void writeReview(){}

    public void rateBook(){}

    public void makeReservation(){}

    public void takeBooksFromReservation(){}

    public void returnsBook(){}


}
