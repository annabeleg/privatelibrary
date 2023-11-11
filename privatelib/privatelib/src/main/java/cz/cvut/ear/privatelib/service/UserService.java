package cz.cvut.ear.privatelib.service;

import cz.cvut.ear.privatelib.dao.UserDao;
import cz.cvut.ear.privatelib.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;


@Service
public class          UserService {
    private final UserDao dao;
    private final PasswordEncoder passwordEncoder;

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
        dao.persist(user);
    }


    @Transactional(readOnly = true)
    public boolean exists(String username) {
        return dao.findByUsername(username) != null;
    }

    //TO DO LIST
    // 1) persist +
    // 2) exists +


}
