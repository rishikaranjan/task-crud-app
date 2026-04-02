package com.example.backend.service;

import com.example.backend.dto.TodoRequestDto;
import com.example.backend.dto.TodoResponseDto;
import com.example.backend.model.Todo;
import com.example.backend.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public List<TodoResponseDto> getAllTasks() {
        return todoRepository.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    public TodoResponseDto addTask(TodoRequestDto todoRequestDto) {
        Todo todo = mapToEntity(todoRequestDto);
        Todo savedTodo = todoRepository.save(todo);
        return mapToResponseDto(savedTodo);
    }

    public TodoResponseDto getTaskById(String id) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
        return mapToResponseDto(todo);
    }

    public TodoResponseDto updateTask(String id, TodoRequestDto updatedTodoRequestDto) {
        Todo existingTodo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

        existingTodo.setTitle(updatedTodoRequestDto.getTitle());
        existingTodo.setDescription(updatedTodoRequestDto.getDescription());
        existingTodo.setCompleted(updatedTodoRequestDto.isCompleted());

        Todo updatedTodo = todoRepository.save(existingTodo);
        return mapToResponseDto(updatedTodo);
    }

    public void deleteTask(String id) {
        todoRepository.deleteById(id);
    }

    private Todo mapToEntity(TodoRequestDto todoRequestDto) {
        Todo todo = new Todo();
        todo.setTitle(todoRequestDto.getTitle());
        todo.setDescription(todoRequestDto.getDescription());
        todo.setCompleted(todoRequestDto.isCompleted());
        return todo;
    }

    private TodoResponseDto mapToResponseDto(Todo todo) {
        TodoResponseDto todoResponseDto = new TodoResponseDto();
        todoResponseDto.setId(todo.getId());
        todoResponseDto.setTitle(todo.getTitle());
        todoResponseDto.setDescription(todo.getDescription());
        todoResponseDto.setCompleted(todo.isCompleted());
        return todoResponseDto;
    }
}