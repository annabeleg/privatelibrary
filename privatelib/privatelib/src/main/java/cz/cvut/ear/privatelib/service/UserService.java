package cz.cvut.ear.privatelib.service;

import cz.cvut.ear.privatelib.dao.UserDao;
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

    @Autowired
    public UserService(UserDao dao, PasswordEncoder passwordEncoder) { // хз почему паспорт инкодер не хочет подключаться
        this.dao = dao;
        this.passwordEncoder = passwordEncoder;
    }
}
