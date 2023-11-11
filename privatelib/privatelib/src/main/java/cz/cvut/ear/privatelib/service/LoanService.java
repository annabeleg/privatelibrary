package cz.cvut.ear.privatelib.service;

import cz.cvut.ear.privatelib.dao.LoanDao;
import cz.cvut.ear.privatelib.dao.ReservationDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoanService {
    private final LoanDao dao;

    @Autowired
    public LoanService(LoanDao dao) {
        this.dao = dao;
    }
}
