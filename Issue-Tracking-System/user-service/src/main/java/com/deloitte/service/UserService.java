package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.Issue;
import com.deloitte.dto.SignUpDto;
import com.deloitte.entity.User;

public interface UserService {
	
	User createUser(SignUpDto signpDto);
	
	User login(String email,String password);
	
	User getUserById(int userId);
	
	List<User> getAllUsers();	
	
	List<Issue> getIssuesByUserId(int userId);

	List<Issue> getIssuesByUsername(String username);

	void deleteUser(int userId);

}
