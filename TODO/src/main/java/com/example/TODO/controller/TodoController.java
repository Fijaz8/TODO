package com.example.TODO.controller;
import com.example.TODO.model.TodoEntity;

import com.example.TODO.service.TodoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "http://localhost:3000")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }


    @GetMapping("/todo")
    public List<TodoEntity> getAllTodos() {
        return todoService.getAllTodos();
    }

    @PostMapping("/topost")
    public TodoEntity createTodo(@RequestBody TodoEntity todo) {
        return todoService.createTodo(todo);
    }


    @PutMapping("/edit")
    public TodoEntity updateTodo(@RequestBody TodoEntity todo) {
        return todoService.updateTodo(todo);
    }


    @DeleteMapping("/todos/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
        return ResponseEntity.noContent().build();
    }
}
