package net.nikhilDigest.JournalApp1.service;

import net.nikhilDigest.JournalApp1.Repository.UserRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserServiceTests {
    @Autowired
    private UserRepository userRepository;

//    @Disabled
//    @Test
//    public void testFindByUserName(){
//        assertNotNull(userRepository.findByUserName("vipul"));
//    }
@ParameterizedTest
@ValueSource(strings = {
        "ram",
        "shyam",
        "vipul",
        "akshit"
})
public void testFindByUserName(String name){
    assertNotNull(userRepository.findByUserName(name));
}
    @Test
    public void testAdd(){
        assertEquals(4,2+2);
    }
    @ParameterizedTest
    @CsvSource({
            "1,1,2",
            "2,10,12",
            "3,3,9"
    })
    public void test(int a , int b, int expected){
        assertEquals(expected , a+b);
    }


//    @Test
//    public void testDeleteByUserName(){
//        assertTrue(userRepository.deleteByUserName("ram"));
//    }
}
