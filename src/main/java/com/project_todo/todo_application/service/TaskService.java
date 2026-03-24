package com.project_todo.todo_application.service;

import com.project_todo.todo_application.entity.Task;
import com.project_todo.todo_application.entity.User;
import com.project_todo.todo_application.repository.TaskRepository;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Slf4j
@Component
public class TaskService {

    @Autowired
    TaskRepository taskRepository;

    @Autowired
    UserService userService;

    @Transactional
    public void saveTask(Task task, String username){
        try{
            User user = userService.getUserByUsername(username);
            task.setAssignDate(LocalDate.now());
            Task saved = taskRepository.save(task);
            user.getTasks().add(saved);
            userService.saveUser(user);
        } catch (Exception e) {
            log.error("Exception:",e);
        }
    }

    public void saveTask(Task task){
        try{
            taskRepository.save(task);
        } catch (Exception e) {
            log.error("Exception:",e);
        }
    }

    public List<Task> getAllTask(){
        return taskRepository.findAll();
    }

    public Optional<Task> getById(ObjectId id) {
        return taskRepository.findById(id);
    }

    @Transactional
    public boolean deleteById(ObjectId id, String username) {
        boolean removed = false;
        try {
            User user = userService.getUserByUsername(username);
            removed = user.getTasks().removeIf(x -> x.getId().equals(id));
            if(removed){
                userService.saveUser(user);
                taskRepository.deleteById(id);
            }
        } catch (Exception e) {
            throw new RuntimeException("An error occurred while deleting the task"+e);
        }

        return removed;
    }
}
