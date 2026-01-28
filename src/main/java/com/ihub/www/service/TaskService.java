package com.ihub.www.service;

import java.util.List;

import com.ihub.www.dto.request.TaskRequest;
import com.ihub.www.dto.request.TaskStatusUpdateRequest;
import com.ihub.www.dto.response.TaskResponse;

public interface TaskService 
{
	TaskResponse createTask(TaskRequest request);
	
	List<TaskResponse> getAllTasks();
	
	TaskResponse updateTask(Long taskId, TaskStatusUpdateRequest request);
	
}
