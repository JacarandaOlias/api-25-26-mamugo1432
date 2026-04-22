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
import es.api.analistock.dto.pagination.PaginationGETRequest;
import es.api.analistock.exception.advice.AdviceException;
import es.api.analistock.exception.user.UserException;
import es.api.analistock.dto.advice.GetAdvicesResponse;
import es.api.analistock.model.Advice;
import es.api.analistock.service.AdviceService;
import jakarta.validation.Valid;

@RestController
public class ControllerAdvice {

	private final AdviceService adviceService;
	
	public ControllerAdvice(AdviceService adviceService) {
		this.adviceService = adviceService;
	}
	
	@GetMapping("/advices")
	public ResponseEntity<?> getAllAdvices(@RequestParam("pageNum") Optional<String> pageNumParam, @RequestParam("pageSize") Optional<String> pageSizeParam){
		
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
		
		PaginationGETRequest response = new PaginationGETRequest(pageSize, pageNum, pageAdvice.getTotalElements(), content);
		
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/advices/{id}")
	public ResponseEntity<?> getAllAdvices(@PathVariable("id") String idAdviceParam){
		
		Long idAdvice = Long.parseLong(idAdviceParam);
		
		Advice advice = this.adviceService.findById(idAdvice);
		
		GetAdvicesResponse response = new GetAdvicesResponse(advice.getIdAdvice(),
					advice.getPhrase(), advice.getDate(), advice.getAuthor().getFullName(),
					advice.getAuthor().getJob(), advice.getAuthor().getIdAuthor());

		
		return ResponseEntity.ok(response);
	}
	
	@PutMapping("/advices/edit/{id}")
	public ResponseEntity<?> editAdvice(@Valid @RequestBody UpsertAdviceRequest request, BindingResult bindingResult, @PathVariable("id") String idParam){
		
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
	public ResponseEntity<?> deleteAdvice(@PathVariable("id") String idParam){
		Long idAdvice = Long.parseLong(idParam);
		this.adviceService.deleteAdvice(idAdvice);
		return ResponseEntity.ok().body(Map.of("message", "El consejo con id " + idAdvice + " ha sido eliminado con éxito"));
	}
	
	@PostMapping("/advices/create")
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
	public ResponseEntity<?> checkPrhase(@RequestParam Optional<String> phraseParam){
		
		String phrase = phraseParam.orElseThrow(() -> new IllegalArgumentException("No se ha proporcionado la frase"));
		
		boolean response = this.adviceService.existsPrhaseInDB(phrase);
		
		return ResponseEntity.ok(Map.of("existsPhrase", response));
	}
}
