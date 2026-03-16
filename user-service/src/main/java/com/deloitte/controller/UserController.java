package com.deloitte.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.dto.Issue;
import com.deloitte.dto.LoginDto;
import com.deloitte.entity.User;
import com.deloitte.service.UserService;

@RestController
@RequestMapping("${endpoint.user.root}")
public class UserController {

	private static final Logger logger = LoggerFactory.getLogger(UserController.class);

	@Autowired
	private UserService userService;

	@PostMapping("${endpoint.user.signup}")
	public ResponseEntity<User> signUpUser(@RequestBody User user) {

		logger.info("Received signup request for email: {}", user.getEmail());

		User savedUser = userService.signUpUser(user);

		logger.info("User created successfully with id: {}", savedUser.getuserId());

		return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
	}

	@PostMapping("${endpoint.user.login}")
	public ResponseEntity<String> login(@RequestBody LoginDto loginDto) {

		logger.info("Login attempt for email: {}", loginDto.getEmail());

		String result = userService.login(loginDto.getEmail(), loginDto.getPassword());
		if ("Success".equals(result)) {

			logger.info("Login successful for email: {}", loginDto.getEmail());
			
			return ResponseEntity.ok("Login Successful!");
		}

		logger.warn("Invalid login attempt for email: {}", loginDto.getEmail());

		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials!");
	}

	@GetMapping("${endpoint.user.userId}")
	public ResponseEntity<User> getUserById(@PathVariable int userId) {

		logger.info("Fetching user with id: {}", userId);

		User user = userService.getUserById(userId);
		return ResponseEntity.ok(user);
	}

	@GetMapping
	public ResponseEntity<List<User>> getAllUsers() {
		
		logger.info("Fetching all the users");
		
		List<User> user = userService.getAllUsers();
		return ResponseEntity.ok(user);
	}

	// Get issues by user ID - inter service
	@GetMapping("${endpoint.user.userIdIssues}")
	public ResponseEntity<List<Issue>> getUserIssues(@PathVariable int userId) {

		logger.info("Fetching issues for user id: {}", userId);
		
		List<Issue> issues = userService.getUserIssues(userId);
		return ResponseEntity.ok(issues);
	}
}