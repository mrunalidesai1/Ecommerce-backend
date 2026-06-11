package com.example.demo.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.AuthResponse;
import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.repository.UserReposistory;
import com.example.demo.security.JwtUtil;
import com.example.demo.service.AuthService;
import com.example.demo.entity.User;

@Service
public class AurhServiceImpl implements AuthService {
	
	
	 @Autowired
	    UserReposistory repo;

	    @Autowired
	    PasswordEncoder encoder;

	    @Autowired
	    JwtUtil jwtUtil;

	@Override
	public String register(RegisterRequest request) {
		 User user=new User();

	        user.setFullName(
	                request.getFullName());

	        user.setEmail(
	                request.getEmail());

	        user.setPassword(
	                encoder.encode(
	                        request.getPassword()));

	        user.setRole(
	                request.getRole());

	        repo.save(user);

	        return "Registration Successful";
	}

	@Override
	public AuthResponse login(LoginRequest request) {
		 User user=
			        repo.findByEmail(
			                request.getEmail())

			        .orElseThrow();

			        if(!encoder.matches(
			                request.getPassword(),
			                user.getPassword())){

			            throw new RuntimeException(
			                    "Invalid Password");
			        }

			        String token=
			                jwtUtil.generateToken(
			                        user.getEmail());

			        return new AuthResponse(
			                token);
	}

}
