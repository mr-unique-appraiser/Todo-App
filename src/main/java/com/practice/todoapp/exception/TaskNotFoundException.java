package com.practice.todoapp.exception;



public class TaskNotFoundException extends Exception{
	public TaskNotFoundException(String message) {
		super(message);
	}
}
