package cz.cvut.ear.privatelib.service;

import cz.cvut.ear.privatelib.dao.CartDao;
import cz.cvut.ear.privatelib.dao.LoanDao;
import cz.cvut.ear.privatelib.dao.UserDao;
import cz.cvut.ear.privatelib.model.*;
import cz.cvut.ear.privatelib.util.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class LoanService {
    private final LoanDao dao;
    private final CartDao cartDao;
    private final UserDao userDao;


    @Autowired
    public LoanService(LoanDao dao, CartDao cartDao, UserDao userDao) {
        this.dao = dao;
        this.cartDao = cartDao;
        this.userDao = userDao;
    }

    @Transactional
    public Loan makeLoan(Reservation reservation) {
        String loginName = Utils.getCurrentUserLogin().get();
        User user = userDao.findByUsername(loginName);
        Loan loan = new Loan();
        loan.setCustomer(user);

        loan.setItems(reservation.getItems());
//        loan.setDueDate(date);
        reservation.setApprovedByLibrarianBecauseItWasPhysicallyTaken(true);

        for(Book book : loan.getItems()){
            book.setReserved(false);
            book.setLoaned(true);
        }
        //finish here
        dao.persist(loan);
        return loan;
    }
}
