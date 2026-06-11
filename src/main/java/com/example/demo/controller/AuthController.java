package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.AuthResponse;
import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.service.AuthService;

@RestController

@RequestMapping("/auth")

@CrossOrigin(origins="http://localhost:4200")
public class AuthController {
	  @Autowired
	    AuthService service;
	  @PostMapping("/register")

	  public ResponseEntity<?> register(
	  @RequestBody RegisterRequest request){

	  return ResponseEntity.ok(
	          service.register(request));

	  }
	    
	  @PostMapping("/login")

	  public ResponseEntity<?> login(
	  @RequestBody LoginRequest request){

	      return ResponseEntity.ok(
	    		  service.login(request)
	      );
	  }


}
