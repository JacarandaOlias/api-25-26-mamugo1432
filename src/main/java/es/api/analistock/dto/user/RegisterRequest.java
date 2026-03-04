package es.api.analistock.dto.user;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record RegisterRequest(
	
	@NotBlank(message="La contraseña no debe estar vacía")
	String password,
	
	@NotBlank(message="La contraseña no debe estar vacía")
	String confirmPassword,
	
	@NotBlank(message="El nombre completo no puede estar vacío")
	String fullName,
	
	@NotNull(message="La edad no puede estar vacío")
	@Min(value=0, message="La edad debe ser mayor a 0")
	Integer age,
	
	@NotBlank(message="El email no puede estar vacío")
	@Email(message="El email debe tener un formato válido")
	String email,
	
	@NotBlank(message="El sexo no puede estar vacío")
	@Pattern(regexp = "M|F", message="Los valores de este campo deben ser M (Masculino) o F (Femenino)")
	String sex
	) 
{
	
	@AssertTrue(message="Los campos contraseña y confirmContraseña deben ser iguales")
	public  boolean arePasswordsEquals() {
		return this.confirmPassword.equals(this.password);
	}
	
}
