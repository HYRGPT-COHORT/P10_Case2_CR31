package com.deloitte.service;

import com.deloitte.client.IssueFeign;
import com.deloitte.dto.Issue;
import com.deloitte.entity.Project;
import com.deloitte.exception.ProjectNotFoundException;
import com.deloitte.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

	@Autowired
	private ProjectRepository projectRepository;

	@Autowired
	IssueFeign issueFeign;

	@Override
	public Project createProject(Project project) {
		return projectRepository.save(project);
	}

	@Override
	public List<Project> getAllProjects() {
		return projectRepository.findAll();
	}

	@Override
	public Project getProjectById(int projectId) {
		return projectRepository.findById(projectId) .orElseThrow(() -> new ProjectNotFoundException(
                "Project not found for id: " + projectId));
	}

	@Override
	public Project updateProjectById(int projectId, Project project) {
		
		Project updateProject = projectRepository.findById(projectId)
				.orElseThrow(() -> new ProjectNotFoundException("Project not found with id: " + projectId));

		updateProject.setProjectName(project.getProjectName());
		updateProject.setStartDate(project.getStartDate());
		updateProject.setEndDate(project.getEndDate());
		updateProject.setProjectOwner(project.getProjectOwner());
		return projectRepository.save(updateProject);
	}

	@Override
	public boolean deleteProjectById(int projectId) {
		
		if (projectRepository.existsById(projectId)) {
			projectRepository.deleteById(projectId);
			return true;
		}
		throw new ProjectNotFoundException(
	            "Project not found for id: " + projectId);
	}

	@Override
	public List<Project> findByProjectOwner(int projectOwner) {
		return projectRepository.findByProjectOwner(projectOwner);
	}

	@Override
    public List<Issue> getIssuesByProjectId(int projectId) {
        // Check if project exists first
        projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException(
                    "Project not found for id: " + projectId));

        return issueFeign.getIssuesByProjectId(projectId);
    }
	
}
