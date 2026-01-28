package com.ihub.www.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ihub.www.dto.request.TaskRequest;
import com.ihub.www.dto.request.TaskStatusUpdateRequest;
import com.ihub.www.dto.response.TaskResponse;
import com.ihub.www.exception.ResourceNotFoundException;
import com.ihub.www.model.Task;
import com.ihub.www.model.User;
import com.ihub.www.repo.TaskRepository;
import com.ihub.www.repo.UserRepository;

@Service
public class TaskServiceImpl implements TaskService
{
	@Autowired
	TaskRepository taskrepo;
	@Autowired
	UserRepository userrepo;
	
	public TaskResponse createTask(TaskRequest request)
	{
		User user=userrepo.findById(request.getUserId()).orElseThrow(()-> new RuntimeException("User not found"));
		
		Task task=new Task();
		
		task.setTitle(request.getTitle());
		task.setDescription(request.getDescription());
		task.setStatus(request.getStatus());
		task.setUser(user);
		
		Task savedTask=taskrepo.save(task);
		
		return new TaskResponse(
				savedTask.getId(),
				savedTask.getTitle(),
				savedTask.getDescription(),
				savedTask.getStatus(),
				savedTask.getUser().getId()
				);
	}
	
	public List<TaskResponse> getAllTasks()
	{
		List<Task> tasks=taskrepo.findAll(); 
		return tasks.stream().map(task->new TaskResponse(
				task.getId(),
				task.getTitle(),
				task.getDescription(),
				task.getStatus(),
				task.getUser().getId()
				)).collect(Collectors.toList());
	}
	
	@Override                     
	public TaskResponse updateTask(Long taskId, TaskStatusUpdateRequest request)
	{
		Task task=taskrepo.findById(taskId).orElseThrow(()->
						new ResourceNotFoundException("Task not fount with id: "+taskId));
		
		task.setStatus(request.getStatus());
		Task updatedTask=taskrepo.save(task);
		return new TaskResponse(
				updatedTask.getId(),
				updatedTask.getTitle(),
				updatedTask.getDescription(),
				updatedTask.getStatus(),
				updatedTask.getUser().getId()
				);
	}
}