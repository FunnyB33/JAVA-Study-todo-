package com.example.demo.todo;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

@Entity
public class Todo {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank @Size(max = 100)
    private String title;

    private boolean done = false;
    private LocalDateTime createdAt = LocalDateTime.now();

    // getters/setters
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isDone() {
        return done;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setId(Long id){
        this.id = id;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setDone(boolean done) {
        this.done = done;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
