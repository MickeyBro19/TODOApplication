package com.mickey.TODOApplication.service;

import com.mickey.TODOApplication.entity.Todo;
import com.mickey.TODOApplication.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoService {
    private final TodoRepository todoRepository;

    @Transactional
    public void saveTodo(Todo todo) {
        todoRepository.save(todo);
    }

    @Transactional(readOnly = true)
    public List<Todo> getAll() {
        return todoRepository.findAll().stream().toList();
    }

    @Transactional
    public void updateTodo(Long id, Todo oldTodo) {
        Todo newTodo = todoRepository.findById(id).orElseThrow(() -> new RuntimeException("Invalid Id"));
        newTodo.setTaskContent(oldTodo.getTaskContent());
        newTodo.setCompletionStatus(oldTodo.getCompletionStatus());
        todoRepository.save(newTodo);
    }

    public void deleteTodo(Long id) {
        Todo todo=todoRepository.findById(id).orElseThrow(() -> new RuntimeException("Invalid Id"));
        todoRepository.delete(todo);
    }
}
