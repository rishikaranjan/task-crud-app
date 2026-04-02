package com.example.backend.controller;

import com.example.backend.model.Todo;
import com.example.backend.service.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:3000")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping
    public List<Todo> getAllTasks() {
        return todoService.getAllTasks();
    }

    @PostMapping
    public Todo addTask(@RequestBody Todo todo) {
        return todoService.addTask(todo);
    }

    @PutMapping("/{id}")
    public Todo updateTask(@PathVariable String id, @RequestBody Todo todo) {
        return todoService.updateTask(id, todo);
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable String id) {
        todoService.deleteTask(id);
        return "Task deleted successfully";
    }
}