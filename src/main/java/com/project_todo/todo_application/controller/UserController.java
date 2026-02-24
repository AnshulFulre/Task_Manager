package com.project_todo.todo_application.controller;

import com.project_todo.todo_application.entity.Task;
import com.project_todo.todo_application.entity.User;
import com.project_todo.todo_application.service.TaskService;
import com.project_todo.todo_application.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping
    public List<User> getAllUser(){
        return userService.getAllUser();
    }

    @PostMapping
    public void createUser(@RequestBody User user){
        userService.saveUser(user);
    }

    @PutMapping()
    public ResponseEntity<User> updateUser(@RequestParam String username,@RequestBody User user){
        User old = userService.getUserByUsername(username);

        if(old != null){
            old.setUserName(user.getUserName() != null && !user.getUserName().equals("") ? user.getUserName() : old.getUserName());
            old.setPassword(user.getPassword() != null && !user.getPassword().equals("") ? user.getPassword() : old.getPassword());
            userService.saveUser(old);
            return new ResponseEntity<>(old, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
