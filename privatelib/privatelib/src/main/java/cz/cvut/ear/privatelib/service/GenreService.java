package cz.cvut.ear.privatelib.service;

import cz.cvut.ear.privatelib.dao.GenreDao;
import cz.cvut.ear.privatelib.dao.TitleDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GenreService {
    private final GenreDao dao;
    private final TitleDao titleDao;

    @Autowired
    public GenreService(GenreDao dao, TitleDao titleDao) {
        this.dao = dao;
        this.titleDao = titleDao;
    }
}
