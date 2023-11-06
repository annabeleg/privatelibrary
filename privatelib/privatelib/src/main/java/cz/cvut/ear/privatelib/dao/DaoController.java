package cz.cvut.ear.privatelib.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PersistenceException;

import java.util.List;
import java.util.Objects;

public abstract class DaoController<E> implements GenericDao<E> { //abstract class that include methods which will be used to interact with database
    // Не чисти комментарии к функциям, пожалуйста

        @PersistenceContext
        protected EntityManager em;
        protected final Class<E> type;

    protected DaoController(Class<E> type) {this.type = type;}

//    public abstract void update(); update entity // ++
//    public abstract delete(); delete entity // ++
//    public abstract getEntityById(T entity); //get entity by id //++
//    public List<> getAll(); find all instances of class //++

    @Override
    public E getEntityById(Integer id) {
        Objects.requireNonNull(id);
        return em.find(type, id);
    }

    @Override
    public List<E> getAll() {
        try {
            return em.createQuery("SELECT e FROM " + type.getSimpleName() + " e", type).getResultList();
        } catch (RuntimeException e) {
            throw new PersistenceException(e);
        }
    }

    @Override
    public void delete(E entity) {
        Objects.requireNonNull(entity);
        try {
            final E toRemove = em.merge(entity);
            if (toRemove != null) {
                em.remove(toRemove);
            }
        } catch (RuntimeException e) {
            throw new PersistenceException(e);
        }
    }

    @Override
    public E update(E entity) {
        Objects.requireNonNull(entity);
        try {
            return em.merge(entity);
        } catch (RuntimeException e) {
            throw new PersistenceException(e);
        }
    }

}
