package cz.cvut.ear.privatelib.service;

import cz.cvut.ear.privatelib.dao.ReservationDao;
import cz.cvut.ear.privatelib.dao.ReviewDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {
    private final ReviewDao dao;

    @Autowired
    public ReviewService(ReviewDao dao) {
        this.dao = dao;
    }
}
