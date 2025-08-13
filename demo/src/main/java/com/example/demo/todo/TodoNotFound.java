package com.example.demo.todo;

public class TodoNotFound extends RuntimeException{
    public TodoNotFound(Long id) {
        super("Todo " + id + " not found");
    }
}
