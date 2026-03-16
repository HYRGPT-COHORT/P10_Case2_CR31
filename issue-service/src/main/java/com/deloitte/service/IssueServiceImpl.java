package com.deloitte.service;

import com.deloitte.entity.Issue;
import com.deloitte.exception.IssueNotFoundException;
import com.deloitte.repository.IssueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

@Service
public class IssueServiceImpl implements IssueService {

	@Autowired
	private IssueRepository issueRepository;

	@Override
	public Issue createIssue(Issue issue) {
		issue.setCreatedOn(LocalDate.now());
		issue.setLastUpdated(LocalDate.now());
		return issueRepository.save(issue);
	}

	@Override
	public Issue updateIssue(Issue issue) {
		// Check if issue exists first
		issueRepository.findById(issue.getId())
				.orElseThrow(() -> new IssueNotFoundException("Issue not found for id: " + issue.getId()));

		issue.setLastUpdated(LocalDate.now());
		return issueRepository.save(issue);
	}

	@Override
	public Issue getIssueById(int id) {
		return issueRepository.findById(id)
				.orElseThrow(() -> new IssueNotFoundException("Issue not found for id: " + id));
	}

	@Override
	public List<Issue> getAllIssues() {
		return issueRepository.findAll();
	}

	@Override
	public List<Issue> getIssuesByProjectId(int projectId) {
		return issueRepository.findByProjectId(projectId);
	}

	@Override
	public List<Issue> getIssuesByAssigneeId(int assigneeId) {
		return issueRepository.findByAssigneeId(assigneeId);
	}

	@Override
	public boolean deleteIssueById(int id) {
		
		if (issueRepository.existsById(id)) {
			issueRepository.deleteById(id);
			return true;
		}
		throw new IssueNotFoundException("Issue not found for id: " + id);
	}

	@Override
	public List<Issue> getIssuesByOwnerId(int createdBy) {
		if (createdBy <= 0)
			return Collections.emptyList();
		return issueRepository.findByCreatedBy(createdBy);
	}
}