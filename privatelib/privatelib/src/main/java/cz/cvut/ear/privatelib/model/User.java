package cz.cvut.ear.privatelib.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Entity
@Table(name = "EAR_USER")
@NamedQueries({
        @NamedQuery(name = "User.findByUsername", query = "SELECT u FROM User u WHERE u.username = :username")
        //@NamedQuery(name = "User.findById", query = "SELECT u FROM User u WHERE u.userId = :userId")
})
public class User {

    @Id
    @GeneratedValue
    private Integer id;


    @Basic(optional = false)
    @Column(name ="username", nullable = false, unique = true)
    private String username;


    @Basic(optional = false)
    @Column(name ="password", nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private Role role;

    @JsonIgnore
    @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    private Cart cart;

    /*@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true) //перепроверить скобки
    private List<Review> reviews;*/

    //GETTERS AND SETTERS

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

    public void encodePassword(PasswordEncoder encoder) {
        this.password = encoder.encode(password);
    }

    public void erasePassword() {
        this.password = null;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    //*******************************************************

}
