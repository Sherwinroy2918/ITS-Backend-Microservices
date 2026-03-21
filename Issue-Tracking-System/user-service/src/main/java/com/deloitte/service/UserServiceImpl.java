package com.deloitte.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.dto.Issue;
import com.deloitte.dto.SignUpDto;
import com.deloitte.entity.Role;
import com.deloitte.entity.User;
import com.deloitte.exception.EmailAlreadyExistsException;
import com.deloitte.exception.InvalidCredentialsException;
import com.deloitte.exception.InvalidRoleException;
import com.deloitte.exception.UserNotFoundException;
import com.deloitte.feigns.IssueFeign;
import com.deloitte.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

	@Autowired
	UserRepository userRepository;
	
	@Autowired
	IssueFeign issueFeign;

//	@Override
//	public User createUser(SignUpDto signUpDto) {
//		User existingUser = userRepository.findByEmail(signUpDto.getEmail());
//
//		if (existingUser != null) {
//			throw new EmailAlreadyExistsException("Email already registered");
//		}
//
//		Role role;
//		if (signUpDto.getRole().equalsIgnoreCase("ASSIGNEE")) {
//			role = Role.ASSIGNEE;
//		} else if (signUpDto.getRole().equalsIgnoreCase("PROJECT_OWNER")) {
//			role = Role.PROJECT_OWNER;
//		} else if(signUpDto.getRole().equalsIgnoreCase("ADMIN")) {
//			role = Role.ADMIN;
//		}
//		
//		else {
//			throw new InvalidRoleException("Invalid Role.Allowed: ASSIGNEE, PROJECT_OWNER, ADMIN");
//		}
//
//		User user = new User();
//		user.setName(signUpDto.getName());
//		user.setEmail(signUpDto.getEmail());
//		user.setPassword(signUpDto.getPassword());
//		user.setProfile(signUpDto.getProfile());
//		user.setRole(role);
//
//		User saved = userRepository.save(user);
//		return saved;
//	}
	
	@Override
	public User createUser(SignUpDto signUpDto) {

	    User existingUser = userRepository.findByEmail(signUpDto.getEmail());

	    if (existingUser != null) {
	        throw new EmailAlreadyExistsException("Email already registered");
	    }

	    if (signUpDto.getRole() == null || signUpDto.getRole().isBlank()) {
	        throw new InvalidRoleException("Role is required");
	    }

	    Role role;

	    try {
	        role = Role.valueOf(signUpDto.getRole().trim().toUpperCase());
	    } catch (Exception e) {
	        throw new InvalidRoleException("Invalid role. Allowed: ASSIGNEE, PROJECT_OWNER, ADMIN");
	    }

	    User user = new User();
	    user.setName(signUpDto.getName());
	    user.setEmail(signUpDto.getEmail());
	    user.setPassword(signUpDto.getPassword());
	    user.setProfile(signUpDto.getProfile());
	    user.setRole(role);

	    return userRepository.save(user);
	}

	@Override
	public User login(String email, String password) {
		log.info("Login attempt: email='{}'", email);

		User user = userRepository.findByEmailAndPassword(email, password);

		if (user == null) {
			log.warn("Invalid credentials: email='{}'", email);
			throw new InvalidCredentialsException("Invalid email or password");
		}

		log.info("Login success: userId={}, email='{}'", user.getUserId(), user.getEmail());
		return user;
	}

	@Override
	public User getUserById(int userId) {
		log.debug("Fetching user by id: userId={}", userId);

		return userRepository.findById(userId)
				.orElseThrow(() -> {
					log.warn("User not found by id: userId={}", userId);
					return new UserNotFoundException("User not found with id " + userId);
				});
	}

	@Override
	public List<User> getAllUsers() {
		log.debug("Fetching all users");
		List<User> users = userRepository.findAll();
		return users;
	}


	// Interservice Communication

	@Override
	public List<Issue> getIssuesByUserId(int userId) {
		
		userRepository.findById(userId)
				.orElseThrow(() -> {
					log.warn("User not found for issues fetch: userId={}", userId);
					return new UserNotFoundException("User not found with id " + userId);
				});

		List<Issue> issues = issueFeign.getIssuesByAssignee(userId);
		log.info("Fetched issues by user id: userId={}, count={}", userId, issues.size());
		return issues;
	}

	@Override
	public List<Issue> getIssuesByUsername(String username) {

		User user = userRepository.findByName(username);

		if (user == null) {
			log.warn("User not found by username for issues fetch: username='{}'", username);
			throw new UserNotFoundException("User not found with username " + username);
		}

		List<Issue> issues = issueFeign.getIssuesByAssignee(user.getUserId());
		return issues;
	}

	@Override
	public void deleteUser(int userId) {
		log.info("Deleting user by id: userId={}", userId);
		User user = userRepository.findById(userId)
				.orElseThrow(() -> {
					log.warn("User not found for deletion: userId={}", userId);
					return new UserNotFoundException("User not found with id " + userId);
				});
		userRepository.delete(user);
		log.info("User deleted successfully: userId={}", userId);
	}

}