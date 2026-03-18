package es.api.analistock.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import es.api.analistock.dto.user.EditUserRequest;
import es.api.analistock.dto.user.UserDTO;
import es.api.analistock.exception.DatabaseException;
import es.api.analistock.exception.user.UserException;
import es.api.analistock.exception.user.UserNotFoundException;
import es.api.analistock.model.User;
import es.api.analistock.repository.UserRepository;

@Service
public class UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder encoder;
	private final UserAuthService userAuthService;
	
	public UserService(UserRepository userRepository, PasswordEncoder encoder, UserAuthService userAuthService) {
		this.userRepository = userRepository;
		this.encoder = encoder;
		this.userAuthService = userAuthService; 
	}
	
	public UserDTO toDTO(User user) {
	
		UserDTO userDto = new UserDTO();
		
		userDto.setIdUser(user.getIdUser());
		userDto.setUsername(user.getUsername());
		userDto.setEmail(user.getEmail());
		userDto.setRiskProfile(user.getRiskProfile());
		userDto.setRole(user.getRole());
		
		return userDto;
	}
	
	public Page<User> findAll(Integer pageNum, Integer pageSize) throws DatabaseException{
        try {
            Pageable pageable = PageRequest.of(pageNum -1, pageSize);
            return this.userRepository.findAll(pageable);
        } catch (Exception e) {
            throw new DatabaseException();
        }
    }
	
	public User getUserById(Long idUser) {
		return this.userRepository.findById(idUser).orElseThrow(() -> new UserNotFoundException(List.of("No se ha encontrado un usuario con el id proporcionado")));
	}
	
	public User changePassword(Long idUser, String currentPassword, String newPassword) {
		
		User user = this.getUserById(idUser);
		
		if(!this.encoder.matches(currentPassword, user.getPassword())) {
			throw new UserException(List.of("La contraseña actual proporcionada no corresponde con la almacenada para el usuario con id " + idUser));
		}
		
		user.setPassword(this.encoder.encode(newPassword));
		
		return this.userRepository.save(user);
		
	}
	
	public void deleteUser(Long id) {
		
		User user = this.getUserById(id);
		this.userRepository.deleteById(id);
	}
	
	public User editUser(Long idUser, EditUserRequest userInfo) {
		
		User user = this.getUserById(idUser);
		
		this.userAuthService.existsEmailInDB(userInfo.email());
		this.userAuthService.existsUsernameInDB(userInfo.username());
		
		user.setUsername(userInfo.username());
		user.setFullName(userInfo.fullName());
		user.setAge(userInfo.age());
		user.setEmail(userInfo.email());
		user.setSex(userInfo.sex());
		
		return this.userRepository.save(user);
		
	}
	
	
	
}
