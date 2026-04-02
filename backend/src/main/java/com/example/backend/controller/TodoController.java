package com.example.backend.controller;

import com.example.backend.dto.TodoRequestDto;
import com.example.backend.dto.TodoResponseDto;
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
    public List<TodoResponseDto> getAllTasks() {
        return todoService.getAllTasks();
    }

    @PostMapping
    public TodoResponseDto addTask(@RequestBody TodoRequestDto todoRequestDto) {
        return todoService.addTask(todoRequestDto);
    }

    @GetMapping("/{id}")
    public TodoResponseDto getTaskById(@PathVariable String id) {
        return todoService.getTaskById(id);
    }

    @PutMapping("/{id}")
    public TodoResponseDto updateTask(@PathVariable String id, @RequestBody TodoRequestDto todoRequestDto) {
        return todoService.updateTask(id, todoRequestDto);
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable String id) {
        todoService.deleteTask(id);
        return "Task deleted successfully";
    }
}