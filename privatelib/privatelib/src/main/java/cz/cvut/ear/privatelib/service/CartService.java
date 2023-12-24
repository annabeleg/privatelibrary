package cz.cvut.ear.privatelib.service;

import cz.cvut.ear.privatelib.dao.CartDao;
import cz.cvut.ear.privatelib.dao.TitleDao;
import cz.cvut.ear.privatelib.model.Book;
import cz.cvut.ear.privatelib.model.Cart;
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

    @Transactional
    public void addItem(Cart cart, Book book) {
        Objects.requireNonNull(cart);
        Objects.requireNonNull(book);

    }
}
