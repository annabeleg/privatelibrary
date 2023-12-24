package cz.cvut.ear.privatelib.dao;

import cz.cvut.ear.privatelib.model.Genre;
import cz.cvut.ear.privatelib.model.Librarian;
import cz.cvut.ear.privatelib.model.User;
import jakarta.persistence.NoResultException;
import org.springframework.stereotype.Repository;

@Repository
public class LibrarianDao extends AbstractDao<Librarian>{
    public LibrarianDao() {
        super(Librarian.class);
    }

}
