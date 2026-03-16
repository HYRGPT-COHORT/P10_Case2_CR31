package com.deloitte.service;

import java.util.List;
import com.deloitte.dto.Issue;
import com.deloitte.entity.User;

public interface UserService {

	User getUserById(int userId);

	List<User> getAllUsers();

	User signUpUser(User user);

	String login(String email, String password);

	// inter service communication method

	List<Issue> getUserIssues(int userId);
}
