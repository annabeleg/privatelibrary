package cz.cvut.ear.privatelib.service;

import cz.cvut.ear.privatelib.dao.TitleDao;
import cz.cvut.ear.privatelib.model.Author;
import cz.cvut.ear.privatelib.model.Genre;
import cz.cvut.ear.privatelib.model.Title;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
public class TitleService {

    private final TitleDao dao;

    @Autowired
    public TitleService(TitleDao dao) {
        this.dao = dao;
    }

    @Transactional
    public List<Title> findAll(){
        return dao.getAll();
    }

    @Transactional
    public List<Title> findAllByGenre(Genre genre){
        return dao.findAllByGenre(genre);
    }


    @Transactional
    public List<Title> findAllByAuthor(Author author) {
        return dao.findAllTitlesBySingleAuthor(author);
    }

    //add findAllTitlesByMultipleAuthors

    @Transactional(readOnly = true)
    public Title getEntityById(Integer id){
        return dao.getEntityById(id);
    }

    @Transactional
    public void persist(Title title){
        dao.persist(title);
    }

    @Transactional
    public void update(Title title){
        dao.update(title);
    }

    @Transactional
    public void remove(Title title){
        Objects.requireNonNull(title);
        title.setRemoved(true);
        dao.update(title);
    }

}
