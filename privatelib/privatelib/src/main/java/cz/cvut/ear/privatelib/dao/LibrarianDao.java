package cz.cvut.ear.privatelib.dao;

import cz.cvut.ear.privatelib.model.Genre;
import cz.cvut.ear.privatelib.model.Librarian;
import org.springframework.stereotype.Repository;

@Repository
public class LibrarianDao extends AbstractDao<Librarian>{
    public LibrarianDao(Class<Librarian> type) {
        super(type);
    }
}
