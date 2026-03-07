package es.api.analistock.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import es.api.analistock.dto.user.RegisterRequest;
import es.api.analistock.exception.DatabaseException;
import es.api.analistock.exception.UserException;
import es.api.analistock.model.User;
import es.api.analistock.repository.UserRepository;

@Service
public class UserService implements UserDetailsService{

	private final UserRepository userRepository;
	private final PasswordEncoder encoder;
	
	public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.encoder = passwordEncoder;
	}
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		 
			List<User> users = this.userRepository.findByUsernameOrEmail(username, username);
		
		
			if(users==null || users.size()!=1) {
				throw new UsernameNotFoundException("Credenciales Inválidas");
			}
			
			return users.get(0);
	}
	
	public User registrerUser(RegisterRequest userRequest) {
		
		User newUser = new User();
		try {
			
		this.existsUsernameInDB(userRequest.username());
		this.existsEmailInDB(userRequest.email());
		
		newUser.setUsername(userRequest.username());
		newUser.setPassword(this.encoder.encode(userRequest.password()));
		newUser.setFullName(userRequest.fullName());
		newUser.setAge(userRequest.age());
		newUser.setEmail(userRequest.email());
		newUser.setSex(userRequest.sex());
		newUser.setRole("USER");
		
		
			return this.userRepository.save(newUser);
		}catch(UserException e) {
			throw new UserException(e.getMessages());
		}
	}
	
	private Boolean existsUsernameInDB(String username) {
		try {
			
			List<User> users = this.userRepository.findByUsername(username);
			
			if(users.size()>1) throw new Exception();
			
			return users.size()==1;
		}catch(Exception e) {
			throw new UserException(List.of("El username ya existe en la base de datos"));
		}
	}
	
	private Boolean existsEmailInDB(String email) {
		try {
			
			List<User> users = this.userRepository.findByEmail(email);
			
			if(users.size()>1) throw new Exception();
			
			return users.size()==1;
		}catch(Exception e) {
			throw new UserException(List.of("El email ya existe en la base de datos"));
		}
	}
	
	public void encodePasswords() {
		try {
			List<User> users = this.userRepository.getAllUsers();
			
			users.forEach(u ->{
				u.setPassword(encoder.encode(u.getPassword()));
				this.userRepository.save(u);
			});
		}catch(Exception e) {
			throw e;
		}
	}

}
