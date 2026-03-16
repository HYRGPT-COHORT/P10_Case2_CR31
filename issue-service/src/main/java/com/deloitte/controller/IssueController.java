package com.deloitte.controller;

import com.deloitte.entity.Issue;
import com.deloitte.service.IssueService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("${endpoint.issue.root}")// root path
public class IssueController {
	
	private static final Logger logger = LoggerFactory.getLogger(IssueController.class);
	
	@Autowired
	private IssueService issueService;

	
	@PostMapping
	public ResponseEntity<Issue> createIssue(@RequestBody Issue issue) {
	
		logger.info("Received request to create issue for project id: {}", issue.getProjectId());
		
		Issue savedIssue = issueService.createIssue(issue);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedIssue);
	}

	
	@PutMapping
	public ResponseEntity<Issue> updateIssue(@RequestBody Issue issue) {
		
		logger.info("Received request to update issue with id: {}", issue.getId());
		
		Issue updatedIssue = issueService.updateIssue(issue);
		return ResponseEntity.ok(updatedIssue);
	}

	
	@GetMapping("${endpoint.issue.id}")
	public ResponseEntity<Issue> getIssueById(@PathVariable int id) {
		
		logger.info("Fetching issue with id: {}", id);
		
		Issue issue = issueService.getIssueById(id);
		return ResponseEntity.ok(issue);
	}

	
	@GetMapping
	public ResponseEntity<List<Issue>> getAllIssues() {
		
		logger.info("Fetching all issues");
		
		return ResponseEntity.ok(issueService.getAllIssues());
	}

	
	@GetMapping("${endpoint.issue.projectId}")
	public ResponseEntity<List<Issue>> getIssuesByProjectId(@PathVariable int projectId) {
		
		logger.info("Fetching issues for project id: {}", projectId);
		
		return ResponseEntity.ok(issueService.getIssuesByProjectId(projectId));
	}

	
	@GetMapping("${endpoint.issue.assigneeId}")
	public ResponseEntity<List<Issue>> getIssuesByAssigneeId(@PathVariable int assigneeId) {
		
		logger.info("Fetching issues for assignee id: {}", assigneeId);
		
		return ResponseEntity.ok(issueService.getIssuesByAssigneeId(assigneeId));
	}


	@DeleteMapping("${endpoint.issue.id}")
	public ResponseEntity<String> deleteIssueById(@PathVariable int id) {
		
		logger.info("Deleting issue with id: {}", id);
		
		issueService.deleteIssueById(id);
		return ResponseEntity.ok("Issue was successfully deleted");
	}

	
	@GetMapping("${endpoint.issue.createdByOwner}")
	public ResponseEntity<List<Issue>> getIssuesByOwnerId(@PathVariable int createdBy) {
		
		logger.info("Fetching issues for owner id: {}", createdBy);
		
		return ResponseEntity.ok(issueService.getIssuesByOwnerId(createdBy));
	}
}