package com.deloitte.service;

import com.deloitte.entity.Issue;

import java.util.List;

public interface IssueService {

	Issue createIssue(Issue issue);

	Issue updateIssue(Issue issue);

	Issue getIssueById(int id);

	List<Issue> getAllIssues();

	List<Issue> getIssuesByProjectId(int projectId);

	List<Issue> getIssuesByAssigneeId(int assigneeId);

	boolean deleteIssueById(int id);

	List<Issue> getIssuesByOwnerId(int createdBy);
}