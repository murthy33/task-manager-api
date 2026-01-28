package com.ihub.www.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ihub.www.dto.request.TaskRequest;
import com.ihub.www.dto.request.TaskStatusUpdateRequest;
import com.ihub.www.dto.response.TaskResponse;
import com.ihub.www.service.TaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/tasks")
public class TaskController 
{
	@Autowired
	TaskService taskService;
	
	@PostMapping("/add")
	public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest request)
	{
		TaskResponse response=taskService.createTask(request);
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
	@GetMapping("/fetch")
	public ResponseEntity<List<TaskResponse>> getAllTasks()
	{
		return ResponseEntity.ok(taskService.getAllTasks());
	}
	
	@PutMapping("/update/{taskId}")
	public ResponseEntity<TaskResponse> updateTask( @PathVariable Long taskId, @Valid @RequestBody TaskStatusUpdateRequest request)
	{
		TaskResponse response=taskService.updateTask(taskId, request);
		return ResponseEntity.ok(response);
	}
}
