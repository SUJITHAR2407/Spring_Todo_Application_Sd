package com.example.todo.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.stereotype.Service;

import com.example.todo.model.TodoModel;
import com.example.todo.repository.TodoRepository;
import com.example.todo.dto.TodoRequest;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


@Service
public class TodoServiceImpl implements TodoService { //we have to write logic for things defined in
    //todoService interface else it shows error.

    private final TodoRepository todoRepository;


    public TodoServiceImpl(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @Override
    public TodoModel postTodo(TodoRequest request){
        TodoModel todo = new TodoModel();

        todo.setTitle(request.title());
        todo.setDescription(request.description());
        todo.setCompleted(request.completed()!=null && request.completed());
        return todoRepository.save(todo);
    }

    @Override
    public List<TodoModel> getAllTodos(){
        return todoRepository.findAll();
    }

    @Override
    @Cacheable(
        cacheNames = "TodobyId", 
        key = "#p0"
    )
    public TodoModel getTodoById(Long id){
        return todoRepository.findById(id).orElseThrow(
            ()-> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                        "Data not Found"
            )
        );
    }

    @Override
    @CacheEvict( cacheNames = "updateTodobyId", key = "#p0" )
    public TodoModel updateTodo(Long id, TodoRequest request){
        TodoModel todo = getTodoById(id);

        todo.setTitle(request.title());
        todo.setDescription(request.description());
        todo.setCompleted(request.completed()!=null && request.completed());
        return todoRepository.save(todo);
    }

    @Override
    @CacheEvict( cacheNames = "deleteTodobyId", key = "#p0" )

    public void deleteTodo(Long id){
        TodoModel todo = getTodoById(id);
        todoRepository.delete(todo);
    }

    public Page<TodoModel> pagination(Pageable pageable) {
        return todoRepository.findAll(pageable);
    }
}
