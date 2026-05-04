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

import es.api.analistock.dto.pagination.PaginationGETResponse;
import es.api.analistock.dto.stock.GetAllStocksResponse;
import es.api.analistock.dto.stock.GetStockByIdResponse;
import es.api.analistock.dto.stock.UpsertStockRequest;
import es.api.analistock.dto.stock.UpsertStockResponse;
import es.api.analistock.exception.stock.StockException;
import es.api.analistock.model.Stock;
import es.api.analistock.service.StockService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@Tag(name = "Acciones", description = "Operaciones para gestionar las acciones.")
public class ControllerStock {

	private final StockService stockService;
	
	public ControllerStock(StockService stockService) {
		this.stockService = stockService;
	}
	
	@GetMapping("/stocks")
	@Operation(summary = "Obtener todas las acciones de forma paginada",
	description = "Devuelve N acciones dependiendo la página indicada y la cantidad de acciones por página que indiquemos en los parámetros")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Acciones devueltas con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"), 
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> getAllStocks(@Parameter(description = "Número de la página",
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
		
		Page<Stock> pageStocks = this.stockService.findAll(pageNum, pageSize);
		
		List<GetAllStocksResponse> content = pageStocks.stream().map( stock -> 
			 new GetAllStocksResponse(stock.getCompanyName(), stock.getCompanyTicket(), stock.getIdStock(), stock.getRiskScore())
		).toList();
		
		PaginationGETResponse response = new PaginationGETResponse(pageSize, pageNum, pageStocks.getTotalElements(), content);
		
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/stock/{id}")
	@Operation(summary = "Devuelve la acción cuyo id es pasado por parámetro",
	description = "Este endpoint devuelve la acción cuyo id es pasado por parámetro")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Acción devuelta con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> getStockById( @Parameter(description = "Id de la acción",
			example = "1",
			required = true)@PathVariable("id") String idParam){
		
		Long idStock = Long.parseLong(idParam);
		Stock stock = this.stockService.getStockById(idStock);
		GetStockByIdResponse response = new GetStockByIdResponse(stock.getIdStock(), stock.getRiskScore(), stock.getPeRatio(), stock.getPbRatio(), stock.getNetProfitMargin(), stock.getDebtEquity(),
																stock.getFreeCashFlow(), stock.getSolvencyRatio(), stock.getCurrencyRatio(), stock.getDividendYield(),
																stock.getDividendPayoutRatio(), stock.getDate(), stock.getFinancialYear(), stock.getSector(), stock.getCompanyName(),
																stock.getCompanyTicket());
		return ResponseEntity.ok(response);
	}

	@PutMapping("/stock/edit/{id}")
	@Operation(summary = "Edición de la acción",
	description = "Este endpoint edita la acción cuyo Id es pasado por parámetro")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Acción editada con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "403", description = "Rol del usuario no válido"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> editStock(@Valid @RequestBody UpsertStockRequest request, BindingResult bindingResult, @Parameter(description = "Id de la acción",
			example = "1",
			required = true)@PathVariable("id") String idParam){
		
		if(bindingResult.hasErrors()) {
			List<String> errors = bindingResult.getFieldErrors()
									.stream()
									.map( error -> error.getField() + ":" + error.getDefaultMessage())
									.toList();
			throw new StockException(errors);
		}
		
		Long idStock = Long.parseLong(idParam);
		Stock stock = this.stockService.editStock(request, idStock);
		UpsertStockResponse response = this.stockService.StockToUpsertStockResponse(stock);
		return ResponseEntity.ok().body(response);
	}
	
	@DeleteMapping("/stock/delete/{id}")
	@Operation(summary = "Eliminación de una acción",
	description = "Este endpoint elimina de la base de datos la acción cuyo Id es pasado por parámetro")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Acción eliminada con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "403", description = "Rol del usuario no válido"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> deleteStock(@Parameter(description = "Id de la acción",
			example = "1",
			required = true)@PathVariable("id") String idParam){
		Long idStock = Long.parseLong(idParam);
		this.stockService.deleteStockById(idStock);
		return ResponseEntity.ok().body(Map.of("message", "La acción con id " + idStock + " ha sido eliminado con éxito"));
	}
	
	@PostMapping("/stock/create")
	@Operation(summary = "Registro de una acción",
	description = "Este endpoint registra una acción")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "201", description = "Acción registrada con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "403", description = "Rol del usuario no válido"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> createStock(@Valid @RequestBody UpsertStockRequest request, BindingResult bindingResult){
		
		if(bindingResult.hasErrors()) {
			List<String> errors = bindingResult.getFieldErrors()
									.stream()
									.map( error -> error.getField() + ":" + error.getDefaultMessage())
									.toList();
			throw new StockException(errors);
		}
		
		Stock stock = this.stockService.createStock(request);
		UpsertStockResponse response = this.stockService.StockToUpsertStockResponse(stock);
		return ResponseEntity.status(201).body(response);
	}
	
	
}


