package com.example.todo.service;

import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TodoService {
    // create
    TodoModel postTodo(TodoRequest request);

    //read
    List<TodoModel> getAllTodos();

    TodoModel getTodoById(Long id);

    TodoModel updateTodo(Long id, TodoRequest request);

    void deleteTodo(Long id);

    Page<TodoModel> pagination(Pageable pageable); //no need to handle list here like Page<List<TodoModel>> because spring data jpa will handle it automatically.

}