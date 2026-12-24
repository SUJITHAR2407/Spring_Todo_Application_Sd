package com.example.todo.service;

import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;
import java.util.List;

public interface TodoService {
    // create
    TodoModel postTodo(TodoRequest request);

    //read
    List<TodoModel> getAllTodos();

    TodoModel getTodoById(Long id);

    TodoModel updateTodo(Long id, TodoRequest request);

    void deleteTodo(Long id);
}