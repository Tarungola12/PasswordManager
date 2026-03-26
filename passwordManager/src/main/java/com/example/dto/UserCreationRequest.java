package com.example.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserCreationRequest {

	private String userName;
	
	private String userPassword;
	
	private String userEmail;
	
	
}
