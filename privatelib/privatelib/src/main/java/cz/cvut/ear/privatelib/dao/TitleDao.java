package cz.cvut.ear.privatelib.dao;

import cz.cvut.ear.privatelib.model.Author;
import cz.cvut.ear.privatelib.model.Genre;
import cz.cvut.ear.privatelib.model.Title;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;

@Repository
public class TitleDao extends AbstractDao<Title>{
    public TitleDao(Class<Title> type) {
        super(type);
    }

    @Override
    public List<Title> getAll() {
        return manager.createQuery("SELECT t FROM Title t WHERE t.removed = FALSE", Title.class).getResultList();
    }
    public List<Title> findAllByGenre(Genre genre) {
        Objects.requireNonNull(genre);
        return manager.createNamedQuery("Title.findAllByGenre", Title.class).setParameter("genre", genre)
                .getResultList();
    }

    public List<Title> findAllTitlesByAuthor(Author author){
        Objects.requireNonNull(author);
        return manager.createNamedQuery("Title.findByAuthor", Title.class).setParameter("author", author)
                .getResultList();
    }

}
