package com.deloitte.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Project {

	@Id
	@TableGenerator(name = "project_gen", initialValue = 3000, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "project_gen")
	private int projectId;
	private String projectName;
	private int projectOwner;
	private LocalDate startDate;
	private LocalDate endDate;

	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public int getProjectOwner() {
		return projectOwner;
	}

	public void setProjectOwner(int projectOwner) {
		this.projectOwner = projectOwner;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
}