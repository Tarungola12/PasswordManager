package com.example.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Table(name = "user_table")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name = "email_id",unique = true,nullable = false)
	private String userEmail;
	
	@Column(name = "user_name",nullable = false)
	private String userName;
	
	@OneToMany
	@Column(name = "website_name",nullable = false,unique = true)
	private String webSiteName;
	
}
