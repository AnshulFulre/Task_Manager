package com.project_todo.todo_application.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document (collection = "task-entries")
@Data
@NoArgsConstructor
public class Task {

    @Id
    private ObjectId id;

    private String task;

    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate assignDate;

    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate deadline;

    private boolean isCompleted = false;
}
