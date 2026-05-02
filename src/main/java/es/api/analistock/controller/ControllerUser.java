package es.api.analistock.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;	
import es.api.analistock.dto.pagination.PaginationGETRequest;
import es.api.analistock.dto.user.EditPasswordRequest;
import es.api.analistock.dto.user.EditUserRequest;
import es.api.analistock.dto.user.GetUserByIdRequest;
import es.api.analistock.dto.user.UserDTO;
import es.api.analistock.dto.userAuth.RegisterRequest;
import es.api.analistock.exception.DatabaseException;
import es.api.analistock.exception.user.UserException;
import es.api.analistock.model.User;
import es.api.analistock.service.UserService;
import jakarta.validation.Valid;

@RestController
public class ControllerUser {

	private final UserService userService;
	
	public ControllerUser(UserService userService) {
		this.userService = userService;
	}
	
	
	@GetMapping("/users")
	public ResponseEntity<?> getUsers(@RequestParam("pageNum") Optional<String> pageNumParam, @RequestParam("pageSize") Optional<String> pageSizeParam) throws IllegalArgumentException, NumberFormatException, DatabaseException{
		
			String pageNumString = pageNumParam.orElseThrow(() -> new IllegalArgumentException("No se ha enviado el número de la página"));
			String pageSizeString = pageSizeParam.orElseThrow(() -> new IllegalArgumentException("No se ha enviado el tamaño de la página"));
			
			
			Integer pageNum = Integer.parseInt(pageNumString);
			Integer pageSize = Integer.parseInt(pageSizeString);
			
			if(pageNum<1) throw new IllegalArgumentException("El número de la página debe ser mayor a 1");
			
			Page<User> pageUsers = userService.findAll(pageNum, pageSize);
			
			List<GetUserByIdRequest> content = pageUsers.toList().stream().map(user -> new GetUserByIdRequest(user.getIdUser(), user.getUsername(), user.getFullName(), user.getAge(),
					user.getEmail(), user.getSex())).toList();
			
			PaginationGETRequest response = new PaginationGETRequest(pageSize, pageNum, pageUsers.getTotalElements(), content);
			return ResponseEntity.ok(response);
			
	}
	
	@GetMapping("/users/{id}")
	public ResponseEntity<?> getUserById(@PathVariable("id") String idUserParam) {
		
			Long idUser = Long.parseLong(idUserParam);
			User user = this.userService.getUserById(idUser);
			GetUserByIdRequest response = new GetUserByIdRequest(user.getIdUser(), user.getUsername(), user.getFullName(), user.getAge(),
											user.getEmail(), user.getSex());
			return ResponseEntity.ok(response);
			
	}
	
	@PatchMapping("/users/editPassword/{id}")
	public ResponseEntity<?> changePasswordUser(@PathVariable("id") String idUserParam,  @Valid @RequestBody EditPasswordRequest request, BindingResult bindingResult){
		
		
		if(bindingResult.hasErrors()) {
			List<String> errors = bindingResult.getFieldErrors()
									.stream()
									.map( error -> error.getField() + ":" + error.getDefaultMessage())
									.toList();
			throw new UserException(errors);
		}
		
		Long idUser = Long.parseLong(idUserParam);
		
		this.userService.changePassword(idUser, request.currentPassword(), request.newPassword());
		
		return ResponseEntity.ok(Map.of("hasChanged", true));
		
		
	}
	
	
	@DeleteMapping("/users/delete/{id}")
	public ResponseEntity<?> deleteUser(@PathVariable("id") String idParam){
		
		Long id = Long.parseLong(idParam);
		this.userService.deleteUser(id);
		return ResponseEntity.ok().body(Map.of("message", "Usuario con id "+id+" eliminado con éxito"));
			
	}
	
	@PutMapping("/users/edit/{id}")
	public ResponseEntity<?> editUser(@PathVariable("id") String idParam, @Valid @RequestBody EditUserRequest editUserInfo, BindingResult bindingResult){
		
		if(bindingResult.hasErrors()) {
			List<String> errors = bindingResult.getFieldErrors()
									.stream()
									.map( error -> error.getField() + ":" + error.getDefaultMessage())
									.toList();
			throw new UserException(errors);
		}
		
		Long id = Long.parseLong(idParam);
		User user = this.userService.editUser(id, editUserInfo);
		GetUserByIdRequest response = new GetUserByIdRequest(user.getIdUser(),user.getUsername(), user.getFullName(), user.getAge(),
				user.getEmail(), user.getSex());
		
		return ResponseEntity.ok().body(response);
	}
	
	}

