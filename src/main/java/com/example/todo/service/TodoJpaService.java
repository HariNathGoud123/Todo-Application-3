
// Write your code here
package com.example.todo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

import com.example.todo.model.Todo;
import com.example.todo.repository.TodoJpaRepository;
import com.example.todo.repository.TodoRepository;

/**
 * TodoJpaService
 */
@Service
public class TodoJpaService implements TodoRepository {
	@Autowired
	TodoJpaRepository repository;

	@Override
	public ArrayList<Todo> getTodos() {
		List<Todo> todoList = repository.findAll();
		return new ArrayList<>(todoList);
	}

	@Override
	public Todo getTodoById(int todoId) {
		try {
			Todo todo = repository.findById(todoId).get();
			return todo;
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
	}

	@Override
	public Todo addTodo(Todo todo) {
		repository.save(todo);
		return todo;
	}

	@Override
	public Todo updateTodo(int todoId, Todo todo) {
		try {
			Todo newTodo = repository.findById(todoId).get();
			if (todo.getTodo() != null) {
				newTodo.setTodo(todo.getTodo());
			}
			if (todo.getPriority() != null) {
				newTodo.setPriority(todo.getPriority());
			}
			if (todo.getStatus() != null) {
				newTodo.setStatus(todo.getStatus());
			}
			repository.save(newTodo);
			return newTodo;
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
	}

	@Override
	public void deleteTodo(int todoId) {
		try {
			repository.deleteById(todoId);

		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}

	}

}
