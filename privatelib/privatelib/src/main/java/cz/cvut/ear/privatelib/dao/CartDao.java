package cz.cvut.ear.privatelib.dao;

import cz.cvut.ear.privatelib.model.Cart;
import cz.cvut.ear.privatelib.model.User;
import jakarta.persistence.NoResultException;
import org.springframework.stereotype.Repository;

@Repository
public class CartDao extends AbstractDao<Cart>{

    public CartDao() {
        super(Cart.class);
    }

    public Cart findByOwner(User owner) {
        try {
            return manager.createQuery("SELECT c FROM Cart c WHERE c.owner = :owner", Cart.class)
                    .setParameter("owner", owner)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

}
