package cz.cvut.ear.privatelib.dao;

import cz.cvut.ear.privatelib.model.Genre;
import cz.cvut.ear.privatelib.model.Title;

import java.util.List;

public class TitleDao extends AbstractDao<Title>{
    public TitleDao(Class<Title> type) {
        super(type);
    }

    //can not resolve symbol removed??
    @Override
    public List<Title> getAll() {
        return manager.createQuery("SELECT p FROM Title p WHERE p.removed = FALSE", Title.class).getResultList();
    }
}
