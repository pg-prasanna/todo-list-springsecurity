package com.todo.todolist.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import jakarta.validation.constraints.*;

@Data
@Entity
public class Todo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Title cannot be null")
    @NotBlank
    @Schema(name = "title", example = "Complete Spring Boot")
    private String title;

    @NotNull(message = "isCompleted cannot be null")
    private Boolean isCompleted;

//    @Size(min=1, max=255,message = "Description from 0 to 255")
//    private String description;

//    @Email
//    private String email;

}
