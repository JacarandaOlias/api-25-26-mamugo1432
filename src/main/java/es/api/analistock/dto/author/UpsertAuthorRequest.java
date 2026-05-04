package es.api.analistock.dto.author;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record UpsertAuthorRequest(
		
		
		@NotBlank(message="El campo no puede ser nulo, ni estar vacío")
		@Schema(description="Nombre del autor", example="Inma Olías")
		String fullName,
		
		@NotBlank(message="El campo no puede ser nulo, ni estar vacío")
		@Schema(description="Puesto de trabajo del autor", example="Profesora en el IES Jacarandá")
		String job
		) {

}
