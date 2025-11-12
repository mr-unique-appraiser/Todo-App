package com.practice.todoapp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class TodoDTO {
	private Long id;
	private String taskName;
	private String taskDescription;
	private boolean done;
	private boolean active;
	private boolean important;
}
