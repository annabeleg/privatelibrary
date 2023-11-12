package cz.cvut.ear.privatelib.service;

import cz.cvut.ear.privatelib.dao.LibrarianDao;
import cz.cvut.ear.privatelib.dao.UserDao;
import cz.cvut.ear.privatelib.model.Librarian;
import cz.cvut.ear.privatelib.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
public class LibrarianService {
    private final LibrarianDao dao;
    private final PasswordEncoder passwordEncoder;

    final Librarian currentLibrarian = new Librarian(); //simulate logged-in librarian


    @Autowired
    public LibrarianService(LibrarianDao dao, PasswordEncoder passwordEncoder) {
        this.dao = dao;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void persist(Librarian librarian) {
        Objects.requireNonNull(librarian);
        librarian.encodePassword(passwordEncoder);
        dao.persist(librarian);
    }


    @Transactional(readOnly = true)
    public boolean exists(String username) {
        return dao.findByUsername(username) != null;
    }
}
