package cz.cvut.ear.privatelib.service;

import cz.cvut.ear.privatelib.dao.CartDao;
import cz.cvut.ear.privatelib.dao.ReservationDao;
import cz.cvut.ear.privatelib.model.Cart;
import cz.cvut.ear.privatelib.model.Reservation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Objects;

@Service
public class ReservationService {
    private final ReservationDao dao;
    private final CartDao cartDao;
    private final UserService userService;

    @Autowired
    public ReservationService(ReservationDao dao, CartDao cartDao, UserService userService) {
        this.dao = dao;
        this.cartDao = cartDao;
        this.userService = userService;
    }

    //доделать
    @Transactional
    public Reservation create(Cart cart) {
        Objects.requireNonNull(cart);
        final Reservation reservation = new Reservation();
        reservation.setCreated(LocalDateTime.now());
        //finish here
        dao.persist(reservation);
        return reservation;
    }

    @Transactional(readOnly = true)
    public Reservation find(Integer id) {
        return dao.find(id);
    }
}