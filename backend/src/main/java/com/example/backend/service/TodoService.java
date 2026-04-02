package com.example.backend.service;

import com.example.backend.model.Todo;
import com.example.backend.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service

public class TodoService {

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public List<Todo> getAllTasks() {
        return todoRepository.findAll();
    }

    public Todo addTask(Todo todo) {
        return todoRepository.save(todo);
    }

    public Optional<Todo> getTaskById(String id) {
        return todoRepository.findById(id);
    }

    public Todo updateTask(String id, Todo updatedTodo) {
        return todoRepository.findById(id).map(todo -> {
            todo.setTitle(updatedTodo.getTitle());
            todo.setDescription(updatedTodo.getDescription());
            todo.setCompleted(updatedTodo.isCompleted());
            return todoRepository.save(todo);
        }).orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

    }

    public void deleteTask(String id) {
        todoRepository.deleteById(id);
    }
}
   
