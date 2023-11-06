package cz.cvut.ear.privatelib.dao;

import org.springframework.stereotype.Repository;

import java.awt.print.Book;
import java.util.List;

@Repository
public class BookDao {
    /*public BookDao { super(Book.class); }

    @Override
    public List<Book> findAll(){
        return em.createQuery("SELECT b FROM Book WHERE b.removed = FALSE", Book.class).getResultList();
    } */
}
