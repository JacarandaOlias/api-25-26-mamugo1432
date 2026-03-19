package es.api.analistock.dto.author;

import jakarta.validation.constraints.NotBlank;

public record UpsertAuthorRequest(
		
		
		@NotBlank(message="El campo no puede ser nulo, ni estar vacío")
		String fullName,
		
		@NotBlank(message="El campo no puede ser nulo, ni estar vacío")
		String job
		) {

}
