package cz.cvut.ear.privatelib.service;

import cz.cvut.ear.privatelib.dao.BookDao;
import cz.cvut.ear.privatelib.model.Book;

import java.util.List;

public class BookService {
    private final BookDao dao;
    private List<Book> books;

    public BookService(BookDao dao) {
        this.dao = dao;
    }

    /*@Transactional //performs a read operation that returns all records from the database table associated with
    // particular entity
    public List<Book> findAll() { return dao.findAll(); } */

    /* @Transactional
    public void removeBook(Book book){
        Objects.requireNonNull(book);
        book.setRemoved(true);
        dao.update(product);
    } */
}
