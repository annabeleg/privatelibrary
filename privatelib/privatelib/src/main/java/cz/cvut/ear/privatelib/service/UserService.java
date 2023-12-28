package cz.cvut.ear.privatelib.service;

import cz.cvut.ear.privatelib.dao.UserDao;
import cz.cvut.ear.privatelib.model.Cart;
import cz.cvut.ear.privatelib.model.Role;
import cz.cvut.ear.privatelib.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;


@Service
public class UserService {
    private final UserDao userDao;

    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserService(UserDao userDao, PasswordEncoder passwordEncoder) {
        this.userDao = userDao;
        this.passwordEncoder = passwordEncoder;
    }


    /**
     * Save user in database
     * @param user
     */
    @Transactional
    public void persist(User user) {
        Objects.requireNonNull(user);
        //give to user encoded password
        user.encodePassword(passwordEncoder);
        //role
        if (user.getRole() == null) {
            user.setRole(Role.USER); //нужен ли нам класс Constants??
        }
        createCart(user);
        //save
        userDao.persist(user);
    }

    public User findByUsername(String username){
        return userDao.findByUsername(username);
    }

    private void createCart(User user) {
        final Cart cart = new Cart();
        user.setCart(cart);
        cart.setOwner(user);
    }

    @Transactional(readOnly = true)
    public boolean exists(String username) {
        return userDao.findByUsername(username) != null;
    }


    public Cart getCurrentUserCart() {
        final User currentUser = SecurityService.getCurrentUser();
        assert currentUser != null;
        return currentUser.getCart();
    }


}
