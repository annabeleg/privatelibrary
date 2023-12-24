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

    final Librarian currentLibrarian = new Librarian(); //simulate logged-in librarian

}
