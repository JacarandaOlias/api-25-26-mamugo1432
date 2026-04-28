package es.api.analistock.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import es.api.analistock.dto.userAuth.RegisterRequest;
import es.api.analistock.exception.DatabaseException;
import es.api.analistock.exception.user.UserException;
import es.api.analistock.model.User;
import es.api.analistock.repository.UserRepository;
import es.api.analistock.security.JwtUtil;

@Service
public class UserAuthService implements UserDetailsService{

	private final UserRepository userRepository;
	private final PasswordEncoder encoder;
	private final JwtUtil jwtUtil;
	
	public UserAuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
		this.userRepository = userRepository;
		this.encoder = passwordEncoder;
		this.jwtUtil = jwtUtil;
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
			
		if(this.existsUsernameInDB(userRequest.username())) {
			throw new UserException(List.of("El username introducido ya existe en la base de datos"));
		};
		
		
		if(this.existsEmailInDB(userRequest.email())) {
			throw new UserException(List.of("El email introducido ya existe en la base de datos"));
		}
		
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
	
	public boolean existsUsernameInDB(String username) {
			
			List<User> users = this.userRepository.findByUsername(username);
			
			if(users.size()>1) throw new UserException(List.of("Existe más de un registro con ese username. Error de Base de Datos, contacte con el administrador"));

			return !users.isEmpty();
	}
	
	public boolean existsEmailInDB(String email) {
			
			List<User> users = this.userRepository.findByEmail(email);
			
			if(users.size()>1) throw new UserException(List.of("Existe más de un registro con ese email. Error de Base de Datos, contacte con el administrador"));

			return !users.isEmpty();	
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
	
	public boolean isValidToken(String token) {
		try {
			boolean isValid = this.jwtUtil.isTokenValid(token);
			
			if(!isValid) throw new Exception("El token introducido no es válido");
			return isValid;
		}catch(Exception e) {
			throw new UserException(List.of("El token introducido no es válido"));
		}
		
	}

}
