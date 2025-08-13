package com.example.demo.todo;

import java.time.LocalDateTime;

public record TodoResponse(Long id, String title, boolean done, LocalDateTime createdAt) {
    public static TodoResponse from(Todo t) {
        return new TodoResponse(t.getId(), t.getTitle(), t.isDone(), t.getCreatedAt());
    }
}
