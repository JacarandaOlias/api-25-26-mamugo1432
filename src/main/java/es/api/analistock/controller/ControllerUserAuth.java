package es.api.analistock.controller;

import java.util.List;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import es.api.analistock.dto.userAuth.LoginRequest;
import es.api.analistock.dto.userAuth.RegisterRequest;
import es.api.analistock.dto.userAuth.RegisterResponse;
import es.api.analistock.exception.user.UserException;
import es.api.analistock.model.User;
import es.api.analistock.security.JwtUtil;
import es.api.analistock.service.UserAuthService;
import jakarta.validation.Valid;

@RestController
public class ControllerUserAuth {

	private final UserAuthService serviceUser;
	private final AuthenticationManager authenticationManager;
	private final JwtUtil jwtUtil;
	
	public ControllerUserAuth(UserAuthService serviceUser, AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
		super();
		this.serviceUser = serviceUser;
		this.authenticationManager = authenticationManager;
		this.jwtUtil = jwtUtil;
	}
	
	/*
	@GetMapping("/")
	public void encodePasswords() {
		this.serviceUser.encodePasswords();
	}
	*/
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request, BindingResult bindingResult){
		
		if(bindingResult.hasErrors()) {
			List<String> errors = bindingResult.getFieldErrors()
									.stream()
									.map( error -> error.getField() + ":" + error.getDefaultMessage())
									.toList();
			throw new UserException(errors);
		}
		
		Authentication authentication = authenticationManager.authenticate(
	            new UsernamePasswordAuthenticationToken(
	                    request.username(),
	                    request.password()
	            )
	    );
		
		 User user = (User) authentication.getPrincipal();
		 
		 String token = jwtUtil.generateToken(
		            user.getUsername(),
		            user.getEmail(),
		            user.getRole()
		    );

		    return ResponseEntity.ok(Map.of("token", token));
	}
	
	@PostMapping("/register")
	public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request, BindingResult bindingResult){
		
		if(bindingResult.hasErrors()) {
			List<String> errors = bindingResult.getFieldErrors()
									.stream()
									.map( error -> error.getField() + ":" + error.getDefaultMessage())
									.toList();
			throw new UserException(errors);
		}
		
		User savedUser = this.serviceUser.registrerUser(request);
		RegisterResponse response = new RegisterResponse(savedUser.getUsername(), savedUser.getFullName(),
														 savedUser.getEmail(), savedUser.getAge(),
														 savedUser.getSex(), savedUser.getRole());
		
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping("/verifyToken")
	public ResponseEntity<Map<String,Boolean>> verifyToken(@RequestHeader("Authorization") String header){
		
		String token = header.substring(7);
		
		boolean isValid = this.jwtUtil.isTokenValid(token);
		
		return ResponseEntity.ok(Map.of("isValid", isValid));
		
	}
}
