package com.example.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.UserCreationRequest;
import com.example.dto.UserCreationResponse;

@RestController
@RequestMapping("/user/manage/")
public class UserManageController {
	
	@PostMapping
	public ResponseEntity<UserCreationResponse> signupUser(UserCreationRequest userCreationRequest){
		
		return null;
	} 
	
	@DeleteMapping
	public ResponseEntity<UserCreationResponse> deleteAccount(UserCreationRequest userCreationRequest){
		return null;
	}
	
	@PostMapping
	public ResponseEntity<UserCreationResponse> loginUserAndGetJwtToken(UserCreationRequest userCreationRequest){
		
		return null;
	} 

}
