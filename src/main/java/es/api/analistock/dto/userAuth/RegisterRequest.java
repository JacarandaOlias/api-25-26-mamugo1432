package es.api.analistock.dto.userAuth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertFalse;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
	
	@NotBlank(message="El username no debe estar vacío")
	@Size(min = 3, message="Mínimo 3 caracteres")
	@Schema(description="Username", example="lumupa3508")
	String username,
	
	@NotBlank(message="La contraseña no debe estar vacía")
	@Size(min = 5, message="Mínimo 5 caracteres")
	@Schema(description="Contraseña", example="lumupa")
	String password,
	
	@NotBlank(message="La contraseña repetida no debe estar vacía")
	@Size(min = 5, message="Mínimo 5 caracteres")
	@Schema(description="Contraseña repetida", example="lumupa")
	String repeatPassword,
	
	@NotBlank(message="El nombre completo no puede estar vacío")
	@Size(min = 3, message="Mínimo 3 caracteres")
	@Schema(description="Nombre completo del usuario", example="Lucía Muñoz Pacheco")
	String fullName,
	
	@NotNull(message="La edad no puede estar vacío")
	@Min(value=18, message="La edad debe ser como mínimo 18 años")
	@Max(value = 100, message="La edad debe ser como máximo 100 años")
	@Schema(description="Edad del usuario", example="18")
	Integer age,
	
	@NotBlank(message="El email no puede estar vacío")
	@Email(message="El email debe tener un formato válido")
	@Schema(description="Email del usuario", example="lumupa@gmail.com")
	String email,
	
	@NotBlank(message="El sexo no puede estar vacío")
	@Pattern(regexp = "M|F", message="Los valores de este campo deben ser M (Masculino) o F (Femenino)")
	@Schema(description="Sexo del usuario", example="F")
	String sex
	) 
{
	
	@AssertTrue(message="La contraseña y la contraseña repetida tienen que ser iguales")
	public boolean isPasswordsEquals() {
		return this.password.equals(this.repeatPassword);
	}
	
}
