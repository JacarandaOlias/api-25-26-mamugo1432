package es.api.analistock.dto.user;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public record EditPasswordRequest(
		
		@NotBlank(message="La contraseña actual debe contener al menos un caracter")
		String currentPassword,
		
		@NotBlank(message="La nueva contraseña debe tener al menos un caracter")
		String newPassword
		) {
	
	@AssertTrue(message="La contraseña actual y la nueva contraseña no pueden ser la misma")
	public boolean isPasswordsEquals() {
		return !this.currentPassword.equalsIgnoreCase(this.newPassword);
	}
}
