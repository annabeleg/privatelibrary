package cz.cvut.ear.privatelib.dao;

import cz.cvut.ear.privatelib.model.Author;
import org.springframework.stereotype.Repository;

import java.awt.print.Book;
import java.util.List;

@Repository
public class BookDao extends AbstractDao<Book> {


    public BookDao(Class<Book> type) {
        super(type);
    }
}
