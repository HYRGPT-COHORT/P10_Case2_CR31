package com.deloitte.controller;

import com.deloitte.dto.Issue;
import com.deloitte.entity.Project;
import com.deloitte.service.ProjectService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("${endpoint.project.root}")
public class ProjectController {
	
	private static final Logger logger = LoggerFactory.getLogger(ProjectController.class);
	
	@Autowired
	private ProjectService projectService;


	@PostMapping
	public ResponseEntity<Project> createProject(@RequestBody Project project) {
		
		logger.info("Received request to create project: {}", project.getProjectName());
		
		Project saveProject = projectService.createProject(project);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveProject);
	}


	@GetMapping
	public ResponseEntity<List<Project>> getAllProjects() {
		
		logger.info("Fetching all projects");
		
		return ResponseEntity.ok(projectService.getAllProjects());
	}


	@GetMapping("${endpoint.project.projectId}")
	public ResponseEntity<?> getProjectById(@PathVariable int projectId) {
		
		logger.info("Fetching project with id: {}", projectId);
		
		Project project = projectService.getProjectById(projectId);
		return ResponseEntity.ok(project);
	}

	
	@PutMapping("${endpoint.project.projectId}")
	public ResponseEntity<?> updateProjectById(@PathVariable int projectId, @RequestBody Project project) {
		
		logger.info("Updating project with id: {}", projectId);
		
		Project projectUpdated = projectService.updateProjectById(projectId, project);
		return ResponseEntity.ok(projectUpdated);
	}


	@DeleteMapping("${endpoint.project.projectId}")
	public ResponseEntity<String> deleteProjectById(@PathVariable int projectId) {
		
		logger.info("Deleting project with id: {}", projectId);
		
		projectService.deleteProjectById(projectId);
		return ResponseEntity.ok("Project was successfully deleted");
	}

	
	@GetMapping("${endpoint.project.projectOwner}")
	public ResponseEntity<List<Project>> findByProjectOwner(@PathVariable int projectOwner) {
		
		logger.info("Fetching projects for owner id: {}", projectOwner);
		
		return ResponseEntity.ok(projectService.findByProjectOwner(projectOwner));
	}

	// inter service
	@GetMapping("${endpoint.project.projectIdIssues}")
	public ResponseEntity<List<Issue>> getIssuesByProjectId(@PathVariable int projectId) {
		
		logger.info("Fetching issues for project id: {}", projectId);
		
		return ResponseEntity.ok(projectService.getIssuesByProjectId(projectId));
	}

}


