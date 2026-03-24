package com.project_todo.todo_application.controller;

import com.project_todo.todo_application.entity.User;
import com.project_todo.todo_application.repository.UserRepository;
import com.project_todo.todo_application.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;

    @Autowired
    UserRepository userRepository;

    @PutMapping()
    public ResponseEntity<User> updateUser(@RequestBody User user){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User old = userService.getUserByUsername(authentication.getName());

        if(old != null){
            old.setUserName(user.getUserName() != null && !user.getUserName().equals("") ? user.getUserName() : old.getUserName());
            old.setPassword(user.getPassword() != null && !user.getPassword().equals("") ? user.getPassword() : old.getPassword());
            userService.saveNewUser(old);
            return new ResponseEntity<>(old, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteUserById(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();


        userRepository.deleteUserByUserName(authentication.getName());

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
