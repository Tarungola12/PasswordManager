package com.example.controller;

import org.springframework.http.RequestEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.AddPasswordDTO;
import com.example.dto.UserRequestDTO;
import com.example.dto.UserResponse;

@RestController
@RequestMapping("/user/interaction")
public class UserInteractionController {
	
	@GetMapping()
	public RequestEntity<UserResponse> seePassword() {
		
		return null; 
	}
	
	@PostMapping()
	public RequestEntity<UserResponse> addPassword(@RequestBody AddPasswordDTO addPasswordDTO) {
		
		return null; 
	}
	
	@DeleteMapping()
	public RequestEntity<UserResponse> deletePassword(@RequestBody UserRequestDTO userRequestDTO) {
		
		return null; 
	}
	
	
}
