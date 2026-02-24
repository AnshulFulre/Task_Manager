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

    @GetMapping("{username}")
    public ResponseEntity<List<Task>> getAllTasksOfUser(@PathVariable String username){
        User user = userService.getUserByUsername(username);
        List<Task> allTask = user.getTasks();

        if(allTask != null && !allTask.isEmpty())
            return new ResponseEntity<>(allTask, HttpStatus.OK);

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("id/{id}")
    public ResponseEntity<Task> getTask(@PathVariable ObjectId id){
        Optional<Task> task = taskService.getById(id);

        return task.map(entry -> new ResponseEntity<>(entry, HttpStatus.OK)).orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping("{username}")
    public ResponseEntity<Task> createTask(@RequestBody Task task, @PathVariable String username){
        try{
            taskService.saveTask(task, username);
            return new ResponseEntity<>(task, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("{username}/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable ObjectId id, @PathVariable String username){
        taskService.deleteById(id,username);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("{username}/{id}")
    public ResponseEntity<Task> updateTask(
            @PathVariable ObjectId id,
            @RequestBody Task task,
            @PathVariable String username
    ){
        Task old = taskService.getById(id).orElse(null);
        if(old != null){
            old.setTask(task.getTask() != null && !task.getTask().equals("") ? task.getTask() : old.getTask());
            old.setCompleted(task.isCompleted());
            old.setDeadline(task.getDeadline() != null ? task.getDeadline() : old.getDeadline());
            taskService.saveTask(old);
            return new ResponseEntity<>(old, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
