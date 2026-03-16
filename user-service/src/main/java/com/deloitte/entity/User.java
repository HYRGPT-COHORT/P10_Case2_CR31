package com.deloitte.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.TableGenerator;

@Entity
@Table(name = "user")
public class User {

	@Id // we need to mention in the class a column as a primary key

	@TableGenerator(name = "user_gen", initialValue = 2000, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "user_gen") // this line will create one more table with one column
	private int userId;

	@Column(nullable = false) // means not null in db
	private String name;

	@Column(unique=true, nullable = false) 
	private String email;

	@Column(nullable = false)
	private String password;

	private String profileImage;

	@Enumerated(EnumType.STRING)
	private Role role;

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public int getuserId() {
		return userId;
	}

	public void setuserId(int userId) {
		this.userId = userId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getProfile() {
		return profileImage;
	}

	public void setProfile(String profileImage) {
		this.profileImage = profileImage;
	}
	
	

}