package com.project_todo.todo_application.scheduler;

import com.project_todo.todo_application.entity.Task;
import com.project_todo.todo_application.entity.User;
import com.project_todo.todo_application.repository.UserRepository;
import com.project_todo.todo_application.repository.UserRepositoryImpl;
import com.project_todo.todo_application.service.EmailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class EmailNotification {
    @Autowired
    private UserRepositoryImpl userRepository;

    @Autowired private EmailService emailService;

//    @Scheduled(fixedRate = 15000)
    public void sendEmailNotification(){
        List<User> users = userRepository.getUserForNotify();
        for(User user: users){
            List<Task> tasks = user.getTasks();
            if(!tasks.isEmpty()){
                StringBuilder stringBuilder = new StringBuilder();
                int i = 1;
                for (Task task : tasks){
                    stringBuilder.append(i++)
                            .append(". ")
                            .append(task.getTask())
                            .append(" Deadline:")
                            .append(task.getDeadline())
                            .append("\n");
                }
                emailService.sendEmail(user.getEmail(), "Your Incomplete Tasks", stringBuilder.toString());
            }
        }
    }

}
