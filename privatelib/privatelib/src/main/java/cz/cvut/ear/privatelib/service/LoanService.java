package cz.cvut.ear.privatelib.service;

import cz.cvut.ear.privatelib.dao.CartDao;
import cz.cvut.ear.privatelib.dao.LibrarianDao;
import cz.cvut.ear.privatelib.dao.LoanDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoanService {
    private final LoanDao dao;
    private final CartDao cartDao;
    private final LibrarianDao librarianDao;

    @Autowired
    public LoanService(LoanDao dao, CartDao cartDao, LibrarianDao librarianDao) {
        this.dao = dao;
        this.cartDao = cartDao;
        this.librarianDao = librarianDao;
    }
}
