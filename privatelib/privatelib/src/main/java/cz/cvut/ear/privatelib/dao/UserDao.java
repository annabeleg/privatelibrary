package cz.cvut.ear.privatelib.dao;

import cz.cvut.ear.privatelib.model.User;
import jakarta.persistence.NoResultException;
import org.springframework.stereotype.Repository;

@Repository
public class UserDao extends DaoController<User>{
    public UserDao() {
        super(User.class);
    }

    public User findByUsername(String username) {
        try {
            return em.createNamedQuery("User.findByUsername", User.class).setParameter("username", username)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    public User findById(Integer userId){
        try {
            return em.createNamedQuery("User.findById", User.class).setParameter("userId", userId)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
