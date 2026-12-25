package com.example.todo.controller;

import com.example.todo.TodoApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.todo.service.TodoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import org.springframework.web.bind.annotation.PutMapping;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


 @RestController // post, get, put, delete
    // http;//localhost:8080/api/todo/endpoint
    //http;//localhost:8080/api/cart/

@RequestMapping("/api/todo")
public class TodoController {
    //private final TodoApplication todoApplication;
    private final TodoService todoService;

    public TodoController(TodoService todoService, TodoApplication todoApplication) {
        this.todoService = todoService;
        //this.todoApplication = todoApplication;
    }

    @PostMapping("/posttodo")
    public ResponseEntity<TodoModel> postTodo(@Valid @RequestBody TodoRequest request){
        TodoModel todo = todoService.postTodo(request); //service

        return ResponseEntity.status(HttpStatus.CREATED).body(todo);
    }

    @GetMapping("/getalltodo")
    public ResponseEntity<List<TodoModel>> getAllTodos() {
       return ResponseEntity.ok(
        todoService.getAllTodos());
    }
    
    @GetMapping("/gettodobyid/{id}")
    public ResponseEntity<TodoModel>getTodoById(@PathVariable Long id){
        return ResponseEntity.ok(todoService.getTodoById(id));
    }

    @PutMapping("/updatetodo/{id}")
    public ResponseEntity<TodoModel> updateTodo(@PathVariable Long id, @RequestBody TodoRequest request) {
        return ResponseEntity.ok(todoService.updateTodo(id, request));
    }
    @DeleteMapping("/deletetodo/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/page")
    public ResponseEntity<Page<TodoModel>> pagination(
        @PageableDefault( page = 0, size = 5, sort = "id",
            direction = Sort.Direction.ASC ) Pageable pageable ){
        return ResponseEntity.ok(todoService.pagination(pageable));
    }
}



