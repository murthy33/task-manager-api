package com.ihub.www.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ihub.www.dto.request.UserRequest;
import com.ihub.www.dto.response.UserResponse;
import com.ihub.www.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController 
{
	@Autowired
	UserService userService;
	
	@PostMapping("/add")
	public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest request)
	{
		UserResponse response=userService.createUser(request);
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
	@GetMapping("fetch")
	public ResponseEntity<List<UserResponse>> getUsers()
	{
		return ResponseEntity.ok(userService.getAllUsers());
		//return new ResponseEntity<>(userService.getAllUsers(),HttpStatus.OK);
	}
	
	@GetMapping("fetch/{id}")
	public ResponseEntity<UserResponse> getUserById(@PathVariable Long id)
	{
		return ResponseEntity.ok(userService.getUserById(id));
	}
}
