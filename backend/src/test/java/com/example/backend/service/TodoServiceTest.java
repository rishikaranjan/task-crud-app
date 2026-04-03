package com.example.backend.service;

import com.example.backend.model.Todo;
import com.example.backend.repository.TodoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TodoServiceTest {

    @Mock
    private TodoRepository todoRepository;

    @InjectMocks
    private TodoService todoService;

    @Test
    void shouldReturnAllTasks() {
        // Step 1: fake data
        Todo todo1 = new Todo("1", "Task 1", "Desc 1", false);
        Todo todo2 = new Todo("2", "Task 2", "Desc 2", true);

        // Step 2: mock repository behavior
        when(todoRepository.findAll()).thenReturn(Arrays.asList(todo1, todo2));

        // Step 3: call service method
        List<Todo> result = todoService.getAllTasks();

        // Step 4: verify result
        assertEquals(2, result.size());
        assertEquals("Task 1", result.get(0).getTitle());

        // Step 5: verify interaction
        verify(todoRepository, times(1)).findAll();
    }


    @Test
    void shouldAddTask() {
        Todo todo = new Todo(null, "Learn Testing", "JUnit", false);
        Todo saved = new Todo("1", "Learn Testing", "JUnit", false);

        when(todoRepository.save(todo)).thenReturn(saved);

        Todo result = todoService.addTask(todo);

        assertNotNull(result);
        assertEquals("1", result.getId());

        verify(todoRepository, times(1)).save(todo);
    }



}