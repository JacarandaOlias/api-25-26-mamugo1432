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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import es.api.analistock.dto.advice.GetAdvicesResponse;
import es.api.analistock.dto.advice.UpsertAdviceResponse;
import es.api.analistock.dto.author.GetAuthorResponse;
import es.api.analistock.dto.author.UpsertAuthorRequest;
import es.api.analistock.dto.pagination.PaginationGETResponse;
import es.api.analistock.exception.advice.AdviceException;
import es.api.analistock.exception.author.AuthorException;
import es.api.analistock.model.Advice;
import es.api.analistock.model.Author;
import es.api.analistock.service.AuthorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/authors")
@Tag(name = "Autores", description = "Operaciones para gestionar las autores de los consejos.")
public class ControllerAuthor {

	private final AuthorService authorService;
	
	public ControllerAuthor(AuthorService authorService) {
		this.authorService = authorService;
	}
	
	@GetMapping()
	@Operation(summary = "Obtener todos los autores de forma paginada",
	description = "Devuelve N autores dependiendo la página indicada y la cantidad de autores por página que indiquemos en los parámetros")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Autores devueltos con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "403", description = "Rol del usuario no válido"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> getAllAuthors(@Parameter(description = "Número de la página",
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
		
		Page<Author> pageAuthors = this.authorService.findAll(pageNum, pageSize);
		
		List<GetAuthorResponse> content = pageAuthors.stream().map(author -> {
			return new GetAuthorResponse(author.getIdAuthor(),
													author.getFullName(), author.getJob());
		}).toList();
		
		PaginationGETResponse response = new PaginationGETResponse(pageSize, pageNum, pageAuthors.getTotalElements(), content);
		
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/bulk")
	@Operation(summary = "Obtener todos los autores",
	description = "Devuelve todos los autores de forma no páginada para el frontend")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Autores devueltos con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"), 
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> getAuthorsBulk(){
		
		
		
		List<Author> pageAuthors = this.authorService.findAllBulk();
		
		List<GetAuthorResponse> response = pageAuthors.stream().map(author -> {
			return new GetAuthorResponse(author.getIdAuthor(),
													author.getFullName(), author.getJob());
		}).toList();
		
		
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/{id}")
	@Operation(summary = "Devuelve el autor cuyo id es pasado por parámetro",
	description = "Este endpoint devuelve el autor cuyo id es pasado por parámetro")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Autor devuelto con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> getAuthor(@Parameter(description = "Id del autor",
			example = "1",
			required = true)@PathVariable("id") String idParam){
		
		
		Long id = Long.parseLong(idParam);
		
		Author author = this.authorService.findById(id);
		
		GetAuthorResponse response =  new GetAuthorResponse(author.getIdAuthor(),
													author.getFullName(), author.getJob());
		
		return ResponseEntity.ok(response);
	}
	
	@PostMapping()
	@Operation(summary = "Registro de un autor",
	description = "Este endpoint registra un autor")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "201", description = "Autor registrado con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "403", description = "Rol del usuario no válido"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> createAuthor(@Valid @RequestBody UpsertAuthorRequest infoAuthor, BindingResult bindingResult){
		
		if(bindingResult.hasErrors()) {
			List<String> errors = bindingResult.getFieldErrors()
									.stream()
									.map( error -> error.getField() + ":" + error.getDefaultMessage())
									.toList();
			throw new AuthorException(errors);
		}
		
		Author author = this.authorService.createAuthor(infoAuthor);
		
			GetAuthorResponse response = new GetAuthorResponse(author.getIdAuthor(),
													author.getFullName(), author.getJob());
			
		
		return ResponseEntity.status(201).body(response);
		
	}
	
	@PutMapping("/{id}")
	@Operation(summary = "Edición de un autor",
	description = "Este endpoint edita el autor cuyo Id es pasado por parámetro")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Autor editado con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "403", description = "Rol del usuario no válido"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> editAuthor(@Parameter(description = "Id del autor",
			example = "1",
			required = true)@PathVariable String id, @Valid @RequestBody UpsertAuthorRequest infoAuthor, BindingResult bindingResult){
		
		
		if(bindingResult.hasErrors()) {
			List<String> errors = bindingResult.getFieldErrors()
									.stream()
									.map( error -> error.getField() + ":" + error.getDefaultMessage())
									.toList();
			throw new AdviceException(errors);
		}
		
		Long idAuthor= Long.parseLong(id);
		Author author = this.authorService.editAuthor(idAuthor, infoAuthor);
		GetAuthorResponse response = new GetAuthorResponse(author.getIdAuthor(), author.getFullName(), author.getJob());
		return ResponseEntity.ok().body(response);
	}
	
	@DeleteMapping("/{id}")
	@Operation(summary = "Eliminación de un autor",
	description = "Este endpoint elimina de la base de datos el autor cuyo Id es pasado por parámetro")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Autor eliminado con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "403", description = "Rol del usuario no válido"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> deleteAuthor(@Parameter(description = "Id del autor",
			example = "1",
			required = true) @PathVariable String id){
		
		Long idAuthor= Long.parseLong(id);
		this.authorService.deleteById(idAuthor);
		return ResponseEntity.ok().body(Map.of("message", "Se ha eliminado con éxito el author con id: " + idAuthor));
	}
	
}
