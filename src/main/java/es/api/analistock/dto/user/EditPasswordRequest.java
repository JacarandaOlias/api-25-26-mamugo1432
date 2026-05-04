package es.api.analistock.dto.user;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public record EditPasswordRequest(
		
		@NotBlank(message="La contraseña actual debe contener al menos un caracter")
		@Schema(description="Contraseña actual", example="contraseñaActual123")
		String currentPassword,
		
		@NotBlank(message="La nueva contraseña debe tener al menos un caracter")
		@Schema(description="Contraseña nueva", example="contraseñaNueva456")
		String newPassword
		) {
	
	@Schema(hidden = true)
	@AssertTrue(message="La contraseña actual y la nueva contraseña no pueden ser la misma")
	public boolean isPasswordsEquals() {
		return !this.currentPassword.equalsIgnoreCase(this.newPassword);
	}
}
