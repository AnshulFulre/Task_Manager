package com.project_todo.todo_application.service;

import com.project_todo.todo_application.entity.Task;
import com.project_todo.todo_application.entity.User;
import com.project_todo.todo_application.repository.TaskRepository;
import com.project_todo.todo_application.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Slf4j
@Component
public class UserService {

    @Autowired
    UserRepository userRepository;

    public void saveUser(User user){
        try{
            userRepository.save(user);
        } catch (Exception e) {
            log.error("Exception:",e);
        }
    }

    public List<User> getAllUser(){
        return userRepository.findAll();
    }

    public User getUserByUsername(String username) {
        return userRepository.findByUserName(username);
    }

    public void deleteUserById(ObjectId id) {
        userRepository.deleteById(id);
    }
}
