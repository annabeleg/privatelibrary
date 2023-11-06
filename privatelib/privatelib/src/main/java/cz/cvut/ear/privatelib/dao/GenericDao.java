package cz.cvut.ear.privatelib.dao;

import java.util.Collection;
import java.util.List;

public interface GenericDao<E> {

    E getEntityById(Integer id);


    List<E> getAll();


//    void persist(E entity); нужна ли нам єта функция?


    //void persist(Collection<E> entities); нужна ли нам єта функция?


    E update(E entity);


    void delete(E entity);


   // boolean exists(Integer id); нужна ли нам єта функция?
}
