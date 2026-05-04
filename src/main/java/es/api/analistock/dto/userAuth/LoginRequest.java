package es.api.analistock.dto.userAuth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
		
		@NotBlank(message="El username no puede estar vacío")
		@Schema(description="Username", example="mamugo4610")
		String username,
		
		@NotBlank(message="La contraseña no puede estar vacía")
		@Schema(description="Contraseña", example="manuel")
		String password
		
		) {}
