package es.api.analistock.controller;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import es.api.analistock.security.JwtUtil;
import es.api.analistock.service.UserService;

@RestController
public class ControllerUser {

	private final UserService serviceUser;
	private final AuthenticationManager authenticationManager;
	private final JwtUtil jwtUtil;
	
	public ControllerUser(UserService serviceUser, AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
		super();
		this.serviceUser = serviceUser;
		this.authenticationManager = authenticationManager;
		this.jwtUtil = jwtUtil;
	}
	
	@GetMapping("/")
	public void encodePasswords() {
		this.serviceUser.encodePasswords();
	}
	
}
