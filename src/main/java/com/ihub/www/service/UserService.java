package com.ihub.www.service;

import java.util.List;

import com.ihub.www.dto.request.UserRequest;
import com.ihub.www.dto.response.UserResponse;

public interface UserService 
{
	UserResponse createUser(UserRequest request);
	
	List<UserResponse> getAllUsers();
	
	UserResponse getUserById(Long id);
}
