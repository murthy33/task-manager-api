package com.ihub.www.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ihub.www.dto.request.UserRequest;
import com.ihub.www.dto.response.UserResponse;
import com.ihub.www.exception.ResourceNotFoundException;
import com.ihub.www.model.User;
import com.ihub.www.repo.UserRepository;

@Service
public class UserServiceImpl implements UserService
{
	@Autowired
	UserRepository userrepo;

	@Override
	public UserResponse createUser(UserRequest request) 
	{
		User user= new User();
		user.setName(request.getName());
		user.setEmail(request.getEmail());
		
		User savedUser= userrepo.save(user);
		
		return new UserResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail()
        );
	}

	@Override
	public List<UserResponse> getAllUsers() {
		List<User> users=userrepo.findAll();
		
		return users.stream().map(user-> new UserResponse(
				user.getId(),
				user.getName(),
				user.getEmail()
				)).collect(Collectors.toList());
	}

	@Override
	public UserResponse getUserById(Long id) {
		User user=userrepo.findById(id).orElseThrow(()->
		
				new ResourceNotFoundException("User not found with id:"+id));
		return new UserResponse(
				user.getId(),
				user.getName(),
				user.getEmail()
				);
	} 
	
}
