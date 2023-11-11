package cz.cvut.ear.privatelib.dao;

import cz.cvut.ear.privatelib.model.Genre;
import cz.cvut.ear.privatelib.model.Librarian;
import cz.cvut.ear.privatelib.model.User;
import jakarta.persistence.NoResultException;
import org.springframework.stereotype.Repository;

@Repository
public class LibrarianDao extends AbstractDao<Librarian>{
    public LibrarianDao(Class<Librarian> type) {
        super(type);
    }

    public User findByUsername(String username) {
        try {
            return manager.createNamedQuery("Librarian.findByUsername", Librarian.class).setParameter("username", username)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    public User findById(Integer userId){
        try {
            return manager.createNamedQuery("Librarian.findById", Librarian.class).setParameter("userId", userId)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
