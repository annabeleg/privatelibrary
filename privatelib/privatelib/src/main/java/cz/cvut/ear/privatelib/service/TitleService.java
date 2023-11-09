package cz.cvut.ear.privatelib.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TitleService {

    private final TitleService dao;

    @Autowired
    public TitleService(TitleService dao) {
        this.dao = dao;
    }



    //TO DO LIST:
    //1)find all
    //2)find all by category
    //3)find by Id
    //4)persist
    //5)update
    //6)remove

}
