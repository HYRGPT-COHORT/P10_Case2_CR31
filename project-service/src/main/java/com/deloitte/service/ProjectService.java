package com.deloitte.service;

import com.deloitte.dto.Issue;
import com.deloitte.entity.Project;

import java.util.List;

public interface ProjectService {

	Project createProject(Project project);

	List<Project> getAllProjects();

	Project getProjectById(int projectId);

	Project updateProjectById(int projectId, Project project);

	boolean deleteProjectById(int projectId);

	List<Project> findByProjectOwner(int projectOwner);

	List<Issue> getIssuesByProjectId(int projectId);
	
}