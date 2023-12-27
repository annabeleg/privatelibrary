package cz.cvut.ear.privatelib.service;

import cz.cvut.ear.privatelib.dao.ReservationDao;
import cz.cvut.ear.privatelib.dao.ReviewDao;
import cz.cvut.ear.privatelib.model.Review;
import cz.cvut.ear.privatelib.model.Title;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReviewService {
    private final ReviewDao reviewDao;

    @Autowired
    public ReviewService(ReviewDao reviewDao) {
        this.reviewDao = reviewDao;
    }

    @Transactional
    public List<Review> findAll(){
        return reviewDao.getAll();
    }

}
