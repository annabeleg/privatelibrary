package cz.cvut.ear.privatelib.service;

import cz.cvut.ear.privatelib.dao.ReservationDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReservationService {
    private final ReservationDao dao;

    @Autowired
    public ReservationService(ReservationDao dao) {
        this.dao = dao;
    }

}