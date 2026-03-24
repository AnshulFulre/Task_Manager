package com.project_todo.todo_application.repository;

import com.project_todo.todo_application.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, ObjectId> {
    Optional<User> findByUserName(String userName);

    void deleteUserByUserName(String username);
}
