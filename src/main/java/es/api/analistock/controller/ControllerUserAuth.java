package es.api.analistock.controller;

import java.util.List;

import java.util.Map;
import java.util.Optional;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import es.api.analistock.dto.userAuth.LoginRequest;
import es.api.analistock.dto.userAuth.RegisterRequest;
import es.api.analistock.dto.userAuth.RegisterResponse;
import es.api.analistock.exception.user.UserException;
import es.api.analistock.model.User;
import es.api.analistock.security.JwtUtil;
import es.api.analistock.service.MailService;
import es.api.analistock.service.UserAuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@Tag(name = "Autorización", description = "Operaciones para gestionar la autorización de los usuarios de la aplicación.")
public class ControllerUserAuth {

	private final UserAuthService serviceUser;
	private final AuthenticationManager authenticationManager;
	private final JwtUtil jwtUtil;
	private final MailService mailService;
	
	public ControllerUserAuth(UserAuthService serviceUser, AuthenticationManager authenticationManager, JwtUtil jwtUtil, MailService mailService) {
		super();
		this.serviceUser = serviceUser;
		this.authenticationManager = authenticationManager;
		this.jwtUtil = jwtUtil;
		this.mailService = mailService;
	}
	
	/*
	@GetMapping("/")
	public void encodePasswords() {
		this.serviceUser.encodePasswords();
	}
	*/
	
	@PostMapping("/login")
	@Operation(summary = "Login de un usuario",
	description = "Este endpoint loguea un usuario")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Login realizado con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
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
		            user.getRole(),
		            user.getSex(),
		            user.getIdUser()
		    );

		    return ResponseEntity.ok(Map.of("token", token));
	}
	
	@PostMapping("/register")
	@Operation(summary = "Registro de un usuario",
	description = "Este endpoint da de alta un usuario")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "201", description = "Usuario registrado con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request, BindingResult bindingResult) throws Exception{
		
		if(bindingResult.hasErrors()) {
			List<String> errors = bindingResult.getFieldErrors()
									.stream()
									.map( error -> error.getField() + ":" + error.getDefaultMessage())
									.toList();
			throw new UserException(errors);
		}
		
		User savedUser = this.serviceUser.registrerUser(request);
		
	/*	String bodyEmail = """
		        <!DOCTYPE html>
		        <html lang="es">
		        <head>
		            <meta charset="UTF-8">
		            <meta name="viewport" content="width=device-width, initial-scale=1.0">
		            <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
		        </head>
		        <body style="background: linear-gradient(135deg, #c8e6a0, #a8d5a2, #b8ddb0); padding: 40px 0; min-height: 100vh;">
		            <div class="container" style="max-width: 600px;">
		                <div class="card border-0 rounded-4 overflow-hidden" style="box-shadow: 0 8px 32px rgba(45,138,78,0.15);">
		                    <div class="card-header text-white text-center py-4 border-0" style="background-color: #2d6a4f;">
		                        <h2 class="mb-0 fw-bold" style="letter-spacing: 3px; font-family: sans-serif;">BIENVENIDO A ANALISTOCK</h2>
		                    </div>
		                    <div class="card-body p-5" style="background-color: #eaf7ee;">
		                        <p class="fs-5" style="color: #2d6a4f;">Hola, <strong>%s</strong>,</p>
		                        <p style="color: #4a7c59;">Tu cuenta ha sido creada correctamente. Nos alegra tenerte con nosotros.</p>
		                        <div class="rounded-3 p-4 my-4 border-0" style="background-color: #d4edda;">
		                            <h5 class="fw-bold mb-3" style="color: #2d6a4f;">📋 Tus datos de acceso</h5>
		                            <hr style="border-color: #a8d5a2;">
		                            <p class="mb-0" style="color: #3a5a40;"><strong>Nombre de usuario:</strong> <span class="badge rounded-pill px-3 py-2" style="background-color: #2d6a4f; font-size: 0.95rem;">%s</span></p>
		                        </div>
		                        <p class="small" style="color: #4a7c59;">
		                            ⚠️ Guarda tu nombre de usuario en un lugar seguro, lo necesitarás para iniciar sesión.
		                        </p>
		                    </div>
		                    <div class="card-footer text-center py-3 border-0" style="background-color: #c8e6c9; color: #4a7c59;">
		                        <small>© 2026 Analistock · Si no has creado esta cuenta, ignora este mensaje.</small>
		                    </div>
		                </div>
		            </div>
		        </body>
		        </html>
		""".formatted(savedUser.getFullName(), savedUser.getUsername());
		
		mailService.sendEmail(savedUser.getEmail(), "Tu cuenta ha sido creada con éxito", bodyEmail);*/
		
		RegisterResponse response = new RegisterResponse(savedUser.getUsername(), savedUser.getFullName(),
														 savedUser.getEmail(), savedUser.getAge(),
														 savedUser.getSex(), savedUser.getRole());
		
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping("/verifyToken")
	@Operation(summary = "Verificación de token de usuario",
	description = "Este endpoint verifica si el Bearer token de un usuario logueado es válido o no")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Comprobación de la validez del token realizada con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<Map<String,Boolean>> verifyToken(@RequestHeader("Authorization") String header){
		
		String token = header.substring(7);
		boolean isValid = this.serviceUser.isValidToken(token);
		return ResponseEntity.ok(Map.of("isValid", isValid));
		
	}
	
	@GetMapping("/users/check-username")
	@Operation(summary = "Comprobación de un username",
	description = "Este endpoint comprueba si el username que se le ha proporcionado por parámetros existe o no")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Devuelve la comprobación de si existe el username"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> checkUsername(@Parameter(description = "Username a comprobar",
			example = "laboti9890",
			required = true)@RequestParam Optional<String> usernameParam){
		
		String username = usernameParam.orElseThrow(() -> new IllegalArgumentException("No se ha proporcionado el username"));
		
		boolean response = this.serviceUser.existsUsernameInDB(username);
		
		return ResponseEntity.ok(Map.of("existsUsername", response));
	}
	
	@GetMapping("/users/check-email")
	@Operation(summary = "Comprobación de un email",
	description = "Este endpoint comprueba si el email que se le ha proporcionado por parámetros existe o no")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Devuelve la comprobación de si existe el email"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> checkEmail(@Parameter(description = "Email a comprobar",
			example = "inma@gmail.com",
			required = true)@RequestParam Optional<String> emailParam){
		
		String email = emailParam.orElseThrow(() -> new IllegalArgumentException("No se ha proporcionado el email"));
		
		boolean response = this.serviceUser.existsEmailInDB(email);
		
		return ResponseEntity.ok(Map.of("existsEmail", response));
	}
}
