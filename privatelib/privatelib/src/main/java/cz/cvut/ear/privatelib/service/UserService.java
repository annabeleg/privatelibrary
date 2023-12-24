package cz.cvut.ear.privatelib.service;

import cz.cvut.ear.privatelib.dao.UserDao;
import cz.cvut.ear.privatelib.model.Cart;
import cz.cvut.ear.privatelib.model.Role;
import cz.cvut.ear.privatelib.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.Objects;


@Service
public class UserService {
    private final UserDao dao;
    private final PasswordEncoder passwordEncoder;

    //???
    final User currentUser = new User(); //simulate logged-in user


    @Autowired
    public UserService(UserDao dao, PasswordEncoder passwordEncoder) {
        this.dao = dao;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void persist(User user) {
        Objects.requireNonNull(user);
        user.encodePassword(passwordEncoder);
        if (user.getRole() == null) {
            user.setRole(Role.USER); //нужен ли нам класс Constants??
        }
        createCart(user);
        dao.persist(user);
    }

    private void createCart(User user) {
        final Cart cart = new Cart();
        user.setCart(cart);
        cart.setOwner(user);
    }

    @Transactional(readOnly = true)
    public boolean exists(String username) {
        return dao.findByUsername(username) != null;
    }

    //getCurrentUserCart() -- нужно ли??



}
