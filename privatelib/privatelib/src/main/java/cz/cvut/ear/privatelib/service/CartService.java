package cz.cvut.ear.privatelib.service;

import cz.cvut.ear.privatelib.dao.CartDao;
import cz.cvut.ear.privatelib.dao.TitleDao;
import cz.cvut.ear.privatelib.model.Book;
import cz.cvut.ear.privatelib.model.Cart;
import cz.cvut.ear.privatelib.model.Title;
import cz.cvut.ear.privatelib.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
public class CartService {
    private final CartDao dao;

    private final TitleDao titleDao;

    public CartService(CartDao dao, TitleDao titleDao) {
        this.dao = dao;
        this.titleDao = titleDao;
    }

    //возможно, нужно будет убрать потом, нет надобности
    @Transactional(readOnly = true)
    public Cart findByOwner(User owner) {
        return dao.findByOwner(owner);
    }

    /**
     * Adds a certain book to cart
     * @param cart Target cart
     * @param book Book to add to reservation cart
     */
    @Transactional
    public void addBook(Cart cart, Book book) {
        Objects.requireNonNull(cart);
        Objects.requireNonNull(book);
        cart.addBookToReservationCart(book);
        //update book amount in cart
        final Title title = book.getTitle();
        if(title.getNumberOfItems() < book.getNumberOfItems()) {
            throw new RuntimeException(); //здесь другая ошибка должна быть, надо сменить потом
        }
        title.setNumberOfItems(title.getNumberOfItems() - book.getNumberOfItems());
        titleDao.update(title);
        //*************************
        dao.update(cart);
    }

    /**
     * Remove a certain book from cart
     * @param cart Target cart
     * @param bookToRemove Book to remove from reservation cart
     */
    @Transactional
    public void removeBook(Cart cart, Book bookToRemove) {
        Objects.requireNonNull(cart);
        Objects.requireNonNull(bookToRemove);
        cart.removeBookFromReservationCart(bookToRemove);
        //update book amount in cart
        final Title title = bookToRemove.getTitle();
        title.setNumberOfItems(title.getNumberOfItems() + bookToRemove.getNumberOfItems());
        titleDao.update(title);
        //**************************
        dao.update(cart);
    }
}
