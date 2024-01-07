package cz.cvut.ear.privatelib.dao;


import cz.cvut.ear.privatelib.PrivateLibraryApplication;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.jupiter.api.Assertions.*;


@RunWith(SpringRunner.class)
@SpringBootTest(classes = PrivateLibraryApplication.class)
@AutoConfigureTestDatabase
public class UserDaoTest {


   // @Autowired
   // private TestEntityManager em;

    @Autowired
    private UserDao sut;

    @Test
    public void findByUsernameReturnsPersonWithMatchingUsername1() throws Exception{


         int b  =sut.sumNumber(1,2);
        assertEquals(b,3);
    }
    @Test
    public void findByUsernameReturnsNullForUnknownUsername() {
        assertNull(sut.findByUsername("unknownUsername"));
    }

}

