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
import es.api.analistock.dto.pagination.PaginationGETResponse;
import es.api.analistock.dto.user.EditPasswordRequest;
import es.api.analistock.dto.user.EditUserRequest;
import es.api.analistock.dto.user.GetUserByIdResponse;
import es.api.analistock.dto.user.UserDTO;
import es.api.analistock.dto.userAuth.RegisterRequest;
import es.api.analistock.exception.DatabaseException;
import es.api.analistock.exception.user.UserException;
import es.api.analistock.model.User;
import es.api.analistock.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@Tag(name = "Usuarios", description = "Operaciones para gestionar las usuarios de la aplicación.")
public class ControllerUser {

	private final UserService userService;
	
	public ControllerUser(UserService userService) {
		this.userService = userService;
	}
	
	
	@GetMapping("/users")
	@Operation(summary = "Obtener todas los usuarios de forma paginada",
	description = "Devuelve N usuarios dependiendo la página indicada y la cantidad de usuarios por página que indiquemos en los parámetros")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Usuarios devueltos con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "403", description = "Rol del usuario no válido"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> getUsers( @RequestParam("pageNum") Optional<String> pageNumParam,

@Parameter(description = "Número de elementos de la página",
			example = "6",
			required = true) @RequestParam("pageSize") Optional<String> pageSizeParam) throws IllegalArgumentException, NumberFormatException, DatabaseException{
		
			String pageNumString = pageNumParam.orElseThrow(() -> new IllegalArgumentException("No se ha enviado el número de la página"));
			String pageSizeString = pageSizeParam.orElseThrow(() -> new IllegalArgumentException("No se ha enviado el tamaño de la página"));
			
			
			Integer pageNum = Integer.parseInt(pageNumString);
			Integer pageSize = Integer.parseInt(pageSizeString);
			
			if(pageNum<1) throw new IllegalArgumentException("El número de la página debe ser mayor a 1");
			
			Page<User> pageUsers = userService.findAll(pageNum, pageSize);
			
			List<GetUserByIdResponse> content = pageUsers.toList().stream().map(user -> new GetUserByIdResponse(user.getIdUser(), user.getUsername(), user.getFullName(), user.getAge(),
					user.getEmail(), user.getSex())).toList();
			
			PaginationGETResponse response = new PaginationGETResponse(pageSize, pageNum, pageUsers.getTotalElements(), content);
			return ResponseEntity.ok(response);
			
	}
	
	@GetMapping("/users/{id}")
	@Operation(summary = "Devuelve el usuario cuyo id es pasado por parámetro",
	description = "Este endpoint devuelve el usuario cuyo id es pasado por parámetro")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Usuario devuelto con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> getUserById(@Parameter(description = "Id del usuario",
			example = "1",
			required = true)@PathVariable("id") String idUserParam) {
		
			Long idUser = Long.parseLong(idUserParam);
			User user = this.userService.getUserById(idUser);
			GetUserByIdResponse response = new GetUserByIdResponse(user.getIdUser(), user.getUsername(), user.getFullName(), user.getAge(),
											user.getEmail(), user.getSex());
			return ResponseEntity.ok(response);
			
	}
	
	
	//Endpoint no implementado en el Frontend por limitaciones en el envío de correos
	@PatchMapping("/users/editPassword/{id}")
	@Operation(summary = "Edición de contraseña",
	description = "Este endpoint devuelve si la contraseña ha podido cambiarse para el usuario pasado por parámetros")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Comprobación de si la contraseña ha podido cambiarse devuelto con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> changePasswordUser(@Parameter(description = "Id del usuario",
			example = "1",
			required = true)@PathVariable("id") String idUserParam,  @Valid @RequestBody EditPasswordRequest request, BindingResult bindingResult){
		
		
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
	@Operation(summary = "Eliminación de un usuario",
	description = "Este endpoint elimina de la base de datos el usuario cuyo Id es pasado por parámetro")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Usuario eliminado con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "403", description = "Rol del usuario no válido"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> deleteUser(@Parameter(description = "Id del usuario",
			example = "1",
			required = true)@PathVariable("id") String idParam){
		
		Long id = Long.parseLong(idParam);
		this.userService.deleteUser(id);
		return ResponseEntity.ok().body(Map.of("message", "Usuario con id "+id+" eliminado con éxito"));
			
	}
	
	@PutMapping("/users/edit/{id}")
	@Operation(summary = "Edición del usuario",
	description = "Este endpoint edita el usuario cuyo Id es pasado por parámetro")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Acción editada con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "403", description = "Rol del usuario no válido"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> editUser(@Parameter(description = "Id del usuario",
			example = "1",
			required = true)@PathVariable("id") String idParam, @Valid @RequestBody EditUserRequest editUserInfo, BindingResult bindingResult){
		
		if(bindingResult.hasErrors()) {
			List<String> errors = bindingResult.getFieldErrors()
									.stream()
									.map( error -> error.getField() + ":" + error.getDefaultMessage())
									.toList();
			throw new UserException(errors);
		}
		
		Long id = Long.parseLong(idParam);
		User user = this.userService.editUser(id, editUserInfo);
		GetUserByIdResponse response = new GetUserByIdResponse(user.getIdUser(),user.getUsername(), user.getFullName(), user.getAge(),
				user.getEmail(), user.getSex());
		
		return ResponseEntity.ok().body(response);
	}
	
	}

