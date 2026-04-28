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

import es.api.analistock.dto.pagination.PaginationGETRequest;
import es.api.analistock.dto.stock.GetAllStocksResponse;
import es.api.analistock.dto.stock.GetStockByIdRequest;
import es.api.analistock.dto.stock.UpsertStockRequest;
import es.api.analistock.dto.stock.UpsertStockResponse;
import es.api.analistock.exception.stock.StockException;
import es.api.analistock.model.Stock;
import es.api.analistock.service.StockService;
import jakarta.validation.Valid;

@RestController
public class ControllerStock {

	private final StockService stockService;
	
	public ControllerStock(StockService stockService) {
		this.stockService = stockService;
	}
	
	@GetMapping("/stocks")
	public ResponseEntity<?> getAllStocks(@RequestParam("pageNum") Optional<String> pageNumParam, @RequestParam("pageSize") Optional<String> pageSizeParam){
		
		String pageNumString = pageNumParam.orElseThrow(() -> new IllegalArgumentException("No se ha enviado el número de la página"));
		String pageSizeString = pageSizeParam.orElseThrow(() -> new IllegalArgumentException("No se ha enviado el tamaño de la página"));
		
		
		Integer pageNum = Integer.parseInt(pageNumString);
		Integer pageSize = Integer.parseInt(pageSizeString);
		
		if(pageNum<1) throw new IllegalArgumentException("El número de la página debe ser mayor a 1");
		
		Page<Stock> pageStocks = this.stockService.findAll(pageNum, pageSize);
		
		List<GetAllStocksResponse> content = pageStocks.stream().map( stock -> 
			 new GetAllStocksResponse(stock.getCompanyName(), stock.getCompanyTicket(), stock.getIdStock(), stock.getRiskScore())
		).toList();
		
		PaginationGETRequest response = new PaginationGETRequest(pageSize, pageNum, pageStocks.getTotalElements(), content);
		
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/stock/{id}")
	public ResponseEntity<?> getStockById(@PathVariable("id") String idParam){
		
		Long idStock = Long.parseLong(idParam);
		Stock stock = this.stockService.getStockById(idStock);
		GetStockByIdRequest response = new GetStockByIdRequest(stock.getIdStock(), stock.getRiskScore(), stock.getPeRatio(), stock.getPbRatio(), stock.getNetProfitMargin(), stock.getDebtEquity(),
																stock.getFreeCashFlow(), stock.getSolvencyRatio(), stock.getCurrencyRatio(), stock.getDividendYield(),
																stock.getDividendPayoutRatio(), stock.getDate(), stock.getFinancialYear(), stock.getSector(), stock.getCompanyName(),
																stock.getCompanyTicket());
		return ResponseEntity.ok(response);
	}

	@PutMapping("/stock/edit/{id}")
	public ResponseEntity<?> editStock(@Valid @RequestBody UpsertStockRequest request, BindingResult bindingResult, @PathVariable("id") String idParam){
		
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
	public ResponseEntity<?> deleteStock(@PathVariable("id") String idParam){
		Long idStock = Long.parseLong(idParam);
		this.stockService.deleteStockById(idStock);
		return ResponseEntity.ok().body(Map.of("message", "La acción con id " + idStock + " ha sido eliminado con éxito"));
	}
	
	@PostMapping("/stock/create")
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


