package com.example.exercise.web.rest;

import com.example.exercise.persistence.entity.Todo;
import com.example.exercise.service.TodoService;
import com.example.exercise.web.request.TodoCreateRequest;
import com.example.exercise.web.request.TodoUpdateRequest;
import com.example.exercise.web.response.TodoResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoRestController {

    private final TodoService todoService;

    public TodoRestController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping
    public List<TodoResponse> findAll() {
        List<Todo> todoList = todoService.findAll();

        List<TodoResponse> todoResponseList = new ArrayList<>();
        for (Todo todo : todoList) {
            todoResponseList.add(new TodoResponse(todo));
        }

        return todoResponseList;
    }

    @PostMapping
    public ResponseEntity<TodoResponse> insert(@RequestBody @Validated TodoCreateRequest request) {
        Todo todo = new Todo();
        todo.setDescription(request.description());
        todo.setDeadline(request.deadline());
        todo.setDone(false); // タスク登録時は未完了
        todo.setCreatedAt(LocalDateTime.now());
        todo.setUpdatedAt(LocalDateTime.now());

        todoService.insert(todo);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .pathSegment(todo.getId().toString())
                .build().encode().toUri();
        return ResponseEntity.created(location).body(new TodoResponse(todo));
    }

    @PatchMapping("/{id}")
    public void update(@PathVariable Integer id, @RequestBody TodoUpdateRequest request) {
        Todo todo = new Todo();
        todo.setId(id);
        todo.setDone(request.done());
        todo.setUpdatedAt(LocalDateTime.now());

        todoService.update(todo);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        todoService.delete(id);
    }
}
