package es.api.analistock.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record EditUserRequest(
		
		@NotBlank(message="El campo username ni puede ser nulo ni estar vacío")
		String username,
		
		@NotBlank(message="El campo fullName ni puede ser nulo ni estar vacío")
		String fullName,
		
		@NotNull(message="El campo age no puede estar vacío")
		@Min(value=0, message="El campo age debe tener como mínimo el valor 0")
		Integer age,
		
		@NotBlank(message="El campo email ni puede ser nulo ni estar vacío")
		@Email(message="Eñ campo email debe tener un formato válido")
		String email,
		
		@NotBlank(message="El campo sex ni puede ser nulo ni estar vacío")
		@Pattern(regexp = "M|F", message="Lo valores válidos para este campo son M(Masculino) ó F(Femenino)")
		String sex
		
		) {}
