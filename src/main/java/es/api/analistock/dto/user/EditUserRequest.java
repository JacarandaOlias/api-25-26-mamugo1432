package es.api.analistock.dto.user;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record EditUserRequest(
		
		
		@NotBlank(message="El username no debe estar vacío")
		@Size(min = 3, message="Mínimo 3 caracteres")
		@Schema(description="Nombre de usuario", example="pacome213")
		String username,
		
		@NotBlank(message="El nombre completo no puede estar vacío")
		@Size(min = 3, message="Mínimo 3 caracteres")
		@Schema(description="Nombre completo del usuario", example="Pablo Correa Medina")
		String fullName,
		
		@NotNull(message="La edad no puede estar vacío")
		@Min(value=18, message="La edad debe ser como mínimo 18 años")
		@Max(value = 100, message="La edad debe ser como máximo 100 años")
		@Schema(description="Edad del usuario", example="80")
		Integer age,
		
		@NotBlank(message="El email no puede estar vacío")
		@Email(message="El email debe tener un formato válido")
		@Schema(description="Email del usuario", example="pacome123@gmail.com")
		String email,
		
		@NotBlank(message="El campo sex ni puede ser nulo ni estar vacío")
		@Pattern(regexp = "M|F", message="Lo valores válidos para este campo son M(Masculino) ó F(Femenino)")
		@Schema(description="Sexo del usuario", example="F")
		String sex
		
		) {

	
}
