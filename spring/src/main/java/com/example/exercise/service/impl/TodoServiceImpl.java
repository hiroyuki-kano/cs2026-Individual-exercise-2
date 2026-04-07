package com.example.exercise.service.impl;

import com.example.exercise.exception.TodoNotFoundException;
import com.example.exercise.persistence.entity.Todo;
import com.example.exercise.persistence.mapper.TodoMapper;
import com.example.exercise.service.TodoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TodoServiceImpl implements TodoService {

    private final TodoMapper todoMapper;

    public TodoServiceImpl(TodoMapper todoMapper) {
        this.todoMapper = todoMapper;
    }

    @Transactional(readOnly = true)
    @Override
    public List<Todo> findAll() {
        return todoMapper.findAll();
    }

    @Transactional
    @Override
    public void insert(Todo todo) {
        todoMapper.insert(todo);
    }

    @Transactional
    @Override
    public void update(Todo todo) {
        int count = todoMapper.update(todo);
        if (count == 0) {
            throw new TodoNotFoundException("ID " + todo.getId() + "の投稿が見つかりません。");
        }
    }

    @Transactional
    @Override
    public void delete(Integer id) {
        int count = todoMapper.delete(id);
        if (count == 0) {
            throw new TodoNotFoundException("ID " + id + "の投稿が見つかりません。");
        }
    }
}
