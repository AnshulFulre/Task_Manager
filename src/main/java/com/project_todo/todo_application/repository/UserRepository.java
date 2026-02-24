package com.project_todo.todo_application.repository;

import com.project_todo.todo_application.entity.Task;
import com.project_todo.todo_application.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, ObjectId> {
    User findByUserName(String userName);
}
