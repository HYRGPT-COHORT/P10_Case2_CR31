package com.deloitte.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.deloitte.client.IssueFeign;
import com.deloitte.dto.Issue;
import com.deloitte.entity.User;
import com.deloitte.exception.EmailAlreadyExistsException;
import com.deloitte.exception.UserNotFoundException;
import com.deloitte.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private IssueFeign issueFeign;

	@Override
	public User signUpUser(User user) {

		if (userRepository.findByEmail(user.getEmail()) != null) {
			throw new EmailAlreadyExistsException("Email already exists : " + user.getEmail());
		}
		return userRepository.save(user);
	}

	@Override
	public User getUserById(int userId) {
		return userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("User not found for id: " + userId));
	}

	@Override
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	@Override
	public String login(String email, String password) {
		User user = userRepository.findByEmail(email);
		if (user != null && user.getPassword().equals(password)) {
			return "Success";
		}
		return null;
	}

	// inter service communication method
	@Override
	public List<Issue> getUserIssues(int userId) {

		userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("User not found for id: " + userId));
		
		ResponseEntity<List<Issue>> response = issueFeign.getIssuesByAssigneeId(userId);
		return response.getBody();
	}
	
}

