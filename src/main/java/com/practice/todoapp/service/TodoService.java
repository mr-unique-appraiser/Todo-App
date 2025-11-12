package com.practice.todoapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.todoapp.exception.TaskNotFoundException;
import com.practice.todoapp.model.Todo;
import com.practice.todoapp.repository.TodoRepository;

@Service
public class TodoService {
	
	@Autowired
	private TodoRepository todoRepo;

	public Todo getTaskById(Long id) throws TaskNotFoundException {
		// TODO Auto-generated method stub
		Todo todo=todoRepo.findById(id).orElse(null);
		if(todo==null) {
			throw new TaskNotFoundException("Task not found with given id: "+id);
		}
		return todo;
	}

	public List<Todo> getAllTasks() {
		return todoRepo.findAll();
	}

	public Todo addTask(Todo todo) {
		return todoRepo.save(todo);
	}

	public Todo updateTask(Long id,Todo todo) throws TaskNotFoundException {
		Todo todo1=todoRepo.findById(id).orElse(null);
		if(todo1==null) {
			throw new TaskNotFoundException("Task not found with given id: "+id);
		}
		if(todo.getTaskName()!=null) todo1.setTaskName(todo.getTaskName());
		if(todo.getTaskDescription()!=null) todo1.setTaskDescription(todo.getTaskDescription());
		todo1.setActive(todo.isActive());
		todo1.setDone(todo.isDone());
		todo1.setImportant(todo.isImportant());
		if(todo.isDone()) todo1.setActive(false);
		if(todo.isDone()) todo1.setImportant(false);
		return todoRepo.save(todo1);
	}

	public void deleteTask(Long id) throws TaskNotFoundException {
		// TODO Auto-generated method stub
		Todo todo=todoRepo.findById(id).orElse(null);
		if(todo==null) {
			throw new TaskNotFoundException("Task not found with given id: "+id);
		}
		todoRepo.delete(todo);
	}
	
}
