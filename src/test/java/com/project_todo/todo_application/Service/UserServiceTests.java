package com.project_todo.todo_application.Service;

import com.project_todo.todo_application.service.UserService;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserServiceTests {

    @Autowired
    UserService userService;

    @Disabled
    @Test
    public void testFindByUsername(){
        assertEquals(4,2+2);
        assertNotNull(userService.getUserByUsername("fulre"));
    }

    @ParameterizedTest
    @CsvSource({
            "1,2,3",
            "2,5,7",
            "5,5,25"
    })
    public void test(int a,int b,int expected){
        assertEquals(expected,a+b);
    }

}
