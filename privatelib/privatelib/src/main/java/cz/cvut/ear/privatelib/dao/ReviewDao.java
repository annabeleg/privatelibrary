package cz.cvut.ear.privatelib.dao;

import cz.cvut.ear.privatelib.model.Genre;
import cz.cvut.ear.privatelib.model.Review;
import org.springframework.stereotype.Repository;

@Repository
public class ReviewDao extends AbstractDao<Review> {
    public ReviewDao(Class<Review> type) {
        super(type);
    }
}
