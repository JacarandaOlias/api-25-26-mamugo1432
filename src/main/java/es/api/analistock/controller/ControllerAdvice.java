package es.api.analistock.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import es.api.analistock.dto.advice.UpsertAdviceRequest;
import es.api.analistock.dto.advice.UpsertAdviceResponse;
import es.api.analistock.dto.pagination.PaginationGETResponse;
import es.api.analistock.exception.advice.AdviceException;
import es.api.analistock.exception.user.UserException;
import es.api.analistock.dto.advice.GetAdvicesResponse;
import es.api.analistock.model.Advice;
import es.api.analistock.service.AdviceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

@RestController
@Tag(name = "Consejos", description = "Operaciones para gestionar las consejos de los autores.")
public class ControllerAdvice {

	private final AdviceService adviceService;
	
	public ControllerAdvice(AdviceService adviceService) {
		this.adviceService = adviceService;
	}
	
	@GetMapping("/advices")
	@Operation(summary = "Obtener todos los consejos de forma paginada",
	description = "Devuelve N consejos dependiendo la página indicada y la cantidad de consejos por página que indiquemos en los parámetros")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Consejos devueltos con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"), 
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	
	public ResponseEntity<?> getAllAdvices(
			@Parameter(description = "Número de la página",
						example = "1",
						required = true) @RequestParam("pageNum") Optional<String> pageNumParam,
			
			@Parameter(description = "Número de elementos de la página",
			example = "6",
			required = true) @RequestParam("pageSize") Optional<String> pageSizeParam){
		
		String pageNumString = pageNumParam.orElseThrow(() -> new IllegalArgumentException("No se ha enviado el número de la página"));
		String pageSizeString = pageSizeParam.orElseThrow(() -> new IllegalArgumentException("No se ha enviado el tamaño de la página"));
		
		
		Integer pageNum = Integer.parseInt(pageNumString);
		Integer pageSize = Integer.parseInt(pageSizeString);
		
		if(pageNum<1) throw new IllegalArgumentException("El número de la página debe ser mayor a 1");
		
		Page<Advice> pageAdvice = this.adviceService.findAll(pageNum, pageSize);
		
		List<GetAdvicesResponse> content = pageAdvice.toList().stream().map(advice -> {
			GetAdvicesResponse adviceResponse = new GetAdvicesResponse(advice.getIdAdvice(),
					advice.getPhrase(), advice.getDate(), advice.getAuthor().getFullName(),
					advice.getAuthor().getJob(), advice.getAuthor().getIdAuthor());
			return adviceResponse;
		}).toList();
		
		PaginationGETResponse response = new PaginationGETResponse(pageSize, pageNum, pageAdvice.getTotalElements(), content);
		
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/advices/{id}")
	@Operation(summary = "Devuelve el consejo cuyo id es pasado por parámetro",
	description = "Este endpoint devuelve el consejo cuyo id es pasado por parámetro")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Consejo devuelto con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> getAdviceById(@Parameter(description = "Id del consejo",
			example = "1",
			required = true)@PathVariable("id") String idAdviceParam){
		
		Long idAdvice = Long.parseLong(idAdviceParam);
		
		Advice advice = this.adviceService.findById(idAdvice);
		
		GetAdvicesResponse response = new GetAdvicesResponse(advice.getIdAdvice(),
					advice.getPhrase(), advice.getDate(), advice.getAuthor().getFullName(),
					advice.getAuthor().getJob(), advice.getAuthor().getIdAuthor());

		
		return ResponseEntity.ok(response);
	}
	
	@PutMapping("/advices/edit/{id}")
	@Operation(summary = "Edición de un consejo",
	description = "Este endpoint edita el consejo cuyo Id es pasado por parámetro")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Consejo editado con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "403", description = "Rol del usuario no válido"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> editAdvice(@Valid @RequestBody UpsertAdviceRequest request, BindingResult bindingResult, @Parameter(description = "Id del consejo",
			example = "1",
			required = true)@PathVariable("id") String idParam){
		
		if(bindingResult.hasErrors()) {
			List<String> errors = bindingResult.getFieldErrors()
									.stream()
									.map( error -> error.getField() + ":" + error.getDefaultMessage())
									.toList();
			throw new AdviceException(errors);
		}
		
		Long idAdvice = Long.parseLong(idParam);
		Advice advice = this.adviceService.editAdvice(idAdvice, request);
		UpsertAdviceResponse response = new UpsertAdviceResponse(advice.getIdAdvice(), advice.getPhrase(), advice.getDate(), advice.getAuthor().getIdAuthor());
		return ResponseEntity.ok().body(response);
	}
	
	@DeleteMapping("/advices/delete/{id}")
	@Operation(summary = "Eliminación de un consejo",
	description = "Este endpoint elimina de la base de datos el consejo cuyo Id es pasado por parámetro")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Consejo eliminado con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "403", description = "Rol del usuario no válido"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> deleteAdvice(@Parameter(description = "Id del consejo",
			example = "1",
			required = true)@PathVariable("id") String idParam){
		
		Long idAdvice = Long.parseLong(idParam);
		this.adviceService.deleteAdvice(idAdvice);
		return ResponseEntity.ok().body(Map.of("message", "El consejo con id " + idAdvice + " ha sido eliminado con éxito"));
	}
	
	@PostMapping("/advices/create")
	@Operation(summary = "Registro de un consejo",
	description = "Este endpoint registra un consejo")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "201", description = "Consejo registrado con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "403", description = "Rol del usuario no válido"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> createAdvice(@Valid @RequestBody UpsertAdviceRequest request, BindingResult bindingResult){
		

		
		if(bindingResult.hasErrors()) {
			List<String> errors = bindingResult.getFieldErrors()
									.stream()
									.map( error -> error.getField() + ":" + error.getDefaultMessage())
									.toList();
			throw new AdviceException(errors);
		}
		
		Advice advice = this.adviceService.createAdvice(request);
		
		UpsertAdviceResponse response = new UpsertAdviceResponse(advice.getIdAdvice(), advice.getPhrase(), advice.getDate(), advice.getAuthor().getIdAuthor());
		return ResponseEntity.status(201).body(response);
	}
	
	@GetMapping("/advices/check-phrase")
	@Operation(summary = "Comprobación de una frase",
	description = "Este endpoint comprueba si la frase que se le ha proporcionado por parámetros existe o no")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Devuelve la comprobación de si existe la frase"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "403", description = "Rol del usuario no válido"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> checkPrhase(@Parameter(description = "Frase a comprobar",
			example = "La perseverancia es la clave del éxito.",
			required = true)@RequestParam Optional<String> phraseParam){
		
		String phrase = phraseParam.orElseThrow(() -> new IllegalArgumentException("No se ha proporcionado la frase"));
		
		boolean response = this.adviceService.existsPrhaseInDB(phrase);
		
		return ResponseEntity.ok(Map.of("existsPhrase", response));
	}
}
