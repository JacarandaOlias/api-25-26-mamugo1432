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
import es.api.analistock.dto.pagination.PaginationGETRequest;
import es.api.analistock.exception.advice.AdviceException;
import es.api.analistock.exception.author.AuthorException;
import es.api.analistock.model.Advice;
import es.api.analistock.model.Author;
import es.api.analistock.service.AuthorService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/authors")
public class ControllerAuthor {

	private final AuthorService authorService;
	
	public ControllerAuthor(AuthorService authorService) {
		this.authorService = authorService;
	}
	
	@GetMapping()
	public ResponseEntity<?> getAllAuthors(@RequestParam("pageNum") Optional<String> pageNumParam, @RequestParam("pageSize") Optional<String> pageSizeParam){
		
		String pageNumString = pageNumParam.orElseThrow(() -> new IllegalArgumentException("No se ha enviado el número de la página"));
		String pageSizeString = pageSizeParam.orElseThrow(() -> new IllegalArgumentException("No se ha enviado el tamaño de la página"));
		
		
		Integer pageNum = Integer.parseInt(pageNumString);
		Integer pageSize = Integer.parseInt(pageSizeString);
		
		if(pageNum<1) throw new IllegalArgumentException("El número de la página debe ser mayor a 1");
		
		Page<Author> pageAuthors = this.authorService.findAll(pageNum, pageSize);
		
		List<GetAuthorResponse> content = pageAuthors.stream().map(author -> {
			GetAuthorResponse getAuthorResponse = new GetAuthorResponse(author.getIdAuthor(),
													author.getFullName(), author.getJob());
			return getAuthorResponse;
		}).toList();
		
		PaginationGETRequest response = new PaginationGETRequest(pageSize, pageNum, pageAuthors.getTotalElements(), content);
		
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/bulk")
	public ResponseEntity<?> getAuthorsBulk(){
		
		
		
		List<Author> pageAuthors = this.authorService.findAllBulk();
		
		List<GetAuthorResponse> response = pageAuthors.stream().map(author -> {
			GetAuthorResponse getAuthorResponse = new GetAuthorResponse(author.getIdAuthor(),
													author.getFullName(), author.getJob());
			return getAuthorResponse;
		}).toList();
		
		
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getAuthor(@PathVariable("id") String idParam){
		
		
		Long id = Long.parseLong(idParam);
		
		Author author = this.authorService.findById(id);
		
		GetAuthorResponse response =  new GetAuthorResponse(author.getIdAuthor(),
													author.getFullName(), author.getJob());
		
		return ResponseEntity.ok(response);
	}
	
	@PostMapping()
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
	public ResponseEntity<?> editAuthor(@PathVariable String id, @Valid @RequestBody UpsertAuthorRequest infoAuthor, BindingResult bindingResult){
		
		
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
	public ResponseEntity<?> deleteAuthor(@PathVariable String id){
		Long idAuthor= Long.parseLong(id);
		this.authorService.deleteById(idAuthor);
		return ResponseEntity.ok().body(Map.of("message", "Se ha eliminado con éxito el author con id: " + idAuthor));
	}
	
}
