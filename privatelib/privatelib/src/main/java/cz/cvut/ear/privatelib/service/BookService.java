package cz.cvut.ear.privatelib.service;

import cz.cvut.ear.privatelib.dao.BookDao;
import cz.cvut.ear.privatelib.model.Book;
import cz.cvut.ear.privatelib.model.Title;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class BookService {
    private final BookDao dao;

    @Autowired
    public BookService(BookDao dao) {
        this.dao = dao;
    }


//    @Transactional //performs a read operation that returns all records from the database table associated with
//    // particular entity
//    public List<Book> findAll() { return dao.findAll(); }

//     @Transactional
//    public void removeBook(Book book){
//        Objects.requireNonNull(book);
//        book.setRemoved(true);
//        dao.update(product);
//    }

}
