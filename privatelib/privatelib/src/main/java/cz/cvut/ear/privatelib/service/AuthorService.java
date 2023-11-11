package cz.cvut.ear.privatelib.service;


import cz.cvut.ear.privatelib.dao.AuthorDao;
import cz.cvut.ear.privatelib.dao.TitleDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthorService {
    private final AuthorDao dao;
    private final AuthorDao titleDao;

    @Autowired
    public AuthorService(AuthorDao dao, AuthorDao titleDao) {
        this.dao = dao;
        this.titleDao = titleDao;
    }
}
