package com.project_todo.todo_application.controller;

import com.project_todo.todo_application.entity.Task;
import com.project_todo.todo_application.entity.User;
import com.project_todo.todo_application.service.TaskService;
import com.project_todo.todo_application.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/task")
public class TaskController {

    @Autowired
    TaskService taskService;

    @Autowired
    UserService userService;

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasksOfUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userService.getUserByUsername(username);
        List<Task> allTask = user.getTasks();

        if(allTask != null && !allTask.isEmpty())
            return new ResponseEntity<>(allTask, HttpStatus.OK);

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("id/{id}")
    public ResponseEntity<Task> getTask(@PathVariable ObjectId id){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        User user = userService.getUserByUsername(username);
        List<Task> list = user.getTasks().stream().filter(x -> x.getId().equals(id)).toList();

        if(!list.isEmpty()){
            Optional<Task> task = taskService.getById(id);

            if(task.isPresent()){
                return new ResponseEntity<>(task.get(), HttpStatus.OK);
            }
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
     public ResponseEntity<Task> createTask(@RequestBody Task task){
        try{
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            taskService.saveTask(task, username);
            return new ResponseEntity<>(task, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("id/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable ObjectId id){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        boolean removed = taskService.deleteById(id, username);
        if(removed){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("id/{id}")
    public ResponseEntity<Task> updateTask(
            @PathVariable ObjectId id,
            @RequestBody Task task
    ){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        User user = userService.getUserByUsername(username);
        List<Task> list = user.getTasks().stream().filter(x -> x.getId().equals(id)).toList();

        if(!list.isEmpty()){
            Task old = list.get(0);

            old.setTask(task.getTask() != null && !task.getTask().equals("") ? task.getTask() : old.getTask());
            old.setCompleted(task.isCompleted());
            old.setDeadline(task.getDeadline() != null ? task.getDeadline() : old.getDeadline());
            taskService.saveTask(old);
            return new ResponseEntity<>(old, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
