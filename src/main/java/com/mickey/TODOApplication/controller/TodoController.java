package com.mickey.TODOApplication.controller;

import com.mickey.TODOApplication.entity.Todo;
import com.mickey.TODOApplication.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class TodoController {
    private final TodoService todoService;

    @RequestMapping(value = "/")
    public String getAllTodo(Model model) {
        List<Todo> todos = todoService.getAll();
        model.addAttribute("todos", todos);
        return "todo";
    }

    @RequestMapping(value = "/addtodo", method = RequestMethod.POST)
    public String createTodo(@ModelAttribute Todo todo) {
        todoService.saveTodo(todo);
        return "redirect:/";
    }

    @RequestMapping(value = "/updatetodo/{id}")
    public String updateTodo(@PathVariable Long id, @ModelAttribute Todo todo) {
        todoService.updateTodo(id, todo);
        return "redirect:/";
    }

    @RequestMapping(value = "/deletetodo/{id}")
    public String deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
        return "redirect:/";
    }
}
