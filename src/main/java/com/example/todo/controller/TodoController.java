package com.example.todo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.todo.service.TodoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;           


 @RestController // post, get, put, delete
    // http;//localhost:8080/api/todo/endpoint
    //http;//localhost:8080/api/cart/

@RequestMapping("/api/todo")
public class TodoController {
    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @PostMapping("/posttodo")
    public ResponseEntity<TodoModel> postTodo(@Valid @RequestBody TodoRequest request){
        TodoModel todo = todoService.postTodo(request); //service

        return ResponseEntity.status(HttpStatus.CREATED).body(todo);
    }
    
}
