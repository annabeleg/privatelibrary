package cz.cvut.ear.privatelib.dao;

import cz.cvut.ear.privatelib.PrivateLibraryApplication;
import cz.cvut.ear.privatelib.model.Genre;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.test.context.ActiveProfiles;

import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ComponentScan(basePackageClasses = PrivateLibraryApplication.class, excludeFilters = {
        @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = SystemInitializer.class)})
@ActiveProfiles("test")
public class TitleDaoTest {
    @Autowired
    private TestEntityManager em;

    @Autowired
    private TitleDao sut;

//    @Test
//    public void findAllByCategoryReturnsProductsInSpecifiedCategory() {
//        final Category cat = generateCategory("testCategory");
//
//        final List<Product> products = generateProducts(cat);
//        final List<Product> result = sut.findAll(cat);
//        assertEquals(products.size(), result.size());
//        products.sort(Comparator.comparing(Product::getName));
//        result.sort(Comparator.comparing(Product::getName));
//        for (int i = 0; i < products.size(); i++) {
//            assertEquals(products.get(i).getId(), result.get(i).getId());
//        }
//    }
//
//    private Genre generateGenre(String name) {
//        final Genre cat = new Genre();
//        cat.setName(name);
//        em.persist(cat);
//        return cat;
//    }
}