package cz.cvut.ear.privatelib.dao;

import cz.cvut.ear.privatelib.model.User;
import jakarta.persistence.NoResultException;
import org.springframework.stereotype.Repository;

@Repository
public class UserDao extends AbstractDao<User>{
    public UserDao() {
        super(User.class);
    }


    public User findByUsername(String username) {
        try {
            return (User) manager.createNamedQuery("User.findByUsername")
                    .setParameter("username", username)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    //не знаю, работает ли, и нужно ли?

    /*
    public User findById(Integer userId){
        try {
            return manager.createNamedQuery("User.findById", User.class).setParameter("userId", userId)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    } */
}
