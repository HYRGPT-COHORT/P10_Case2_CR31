package com.deloitte.repository;

import com.deloitte.entity.Issue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IssueRepository extends JpaRepository<Issue, Integer> {

	List<Issue> findByProjectId(int projectId);

	List<Issue> findByAssigneeId(int assigneeId);

	List<Issue> findByCreatedBy(int createdBy);
}