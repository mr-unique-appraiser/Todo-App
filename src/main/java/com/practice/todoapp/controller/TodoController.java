package com.practice.todoapp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.todoapp.dto.TodoDTO;
import com.practice.todoapp.exception.TaskNotFoundException;
import com.practice.todoapp.model.Todo;
import com.practice.todoapp.service.TodoService;

@RestController
@RequestMapping("/api/todo")
public class TodoController {

	@Autowired
	private TodoService todoService;
	
	@GetMapping("/tasks")
	public ResponseEntity<List<TodoDTO>> getAllTasks(){
		List<Todo> todos=todoService.getAllTasks();
		List<TodoDTO> todoDTO=new ArrayList<TodoDTO>();
		for(Todo todo:todos) {
				todoDTO.add(new TodoDTO(todo.getId(),todo.getTaskName(),todo.getTaskDescription(),todo.isDone(),todo.isActive(),todo.isImportant()));
		}
		return new ResponseEntity<>(todoDTO,HttpStatus.OK);
	}
	
	@GetMapping("/tasks/{id}")
	public ResponseEntity<TodoDTO> getTaskById(@PathVariable Long id) throws TaskNotFoundException{
		Todo todo=todoService.getTaskById(id);
		TodoDTO todoDTO=new TodoDTO(todo.getId(),todo.getTaskName(),todo.getTaskDescription(),todo.isDone(),todo.isActive(),todo.isImportant());
		return new ResponseEntity<>(todoDTO,HttpStatus.OK);
	}
	
	@PostMapping("/tasks")
	public ResponseEntity<TodoDTO> addTask(@RequestBody TodoDTO todoDTO){
		Todo todo=todoService.addTask(new Todo(todoDTO.getId(),todoDTO.getTaskName(),todoDTO.getTaskDescription(),todoDTO.isDone(),todoDTO.isActive(),todoDTO.isImportant()));
		TodoDTO todoDTO1=new TodoDTO(todo.getId(),todo.getTaskName(),todo.getTaskDescription(),todo.isDone(),todo.isActive(),todo.isImportant());
		return new ResponseEntity<>(todoDTO1,HttpStatus.OK);
	}
	
	@PutMapping("/tasks/{id}")
	public ResponseEntity<TodoDTO> updateTask(@PathVariable Long id,@RequestBody TodoDTO todoDTO) throws TaskNotFoundException {
		Todo todo=todoService.updateTask(id,new Todo(todoDTO.getId(),todoDTO.getTaskName(),todoDTO.getTaskDescription(),todoDTO.isDone(),todoDTO.isActive(),todoDTO.isImportant()));
		TodoDTO todoDTO1=new TodoDTO(todo.getId(),todo.getTaskName(),todo.getTaskDescription(),todo.isDone(),todo.isActive(),todo.isImportant());
		return new ResponseEntity<>(todoDTO1,HttpStatus.OK);
	}
	
	@DeleteMapping("/tasks/{id}")
	public String deleteTask(@PathVariable Long id) throws TaskNotFoundException {
		todoService.deleteTask(id);
		return "Task deleted with id: "+id;
	}
}
