package com.deloitte.client;

import com.deloitte.dto.Issue;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;


@FeignClient(name = "issue-service",path="/api/issues")
public interface IssueFeign {

	@GetMapping("/project/{projectId}")
	List<Issue> getIssuesByProjectId(@PathVariable("projectId") int projectId);
}

// Don't change the path to property key keep the same url path.