package es.api.analistock.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import es.api.analistock.dto.favoritesStocks.GetFavoritesStocks;
import es.api.analistock.dto.stock.GetAllStocksResponse;
import es.api.analistock.model.FavoritesStocksUser;
import es.api.analistock.model.FavoritesStocksUserId;
import es.api.analistock.model.Stock;
import es.api.analistock.service.FavoritesStocksUsersService;
import es.api.analistock.service.StockService;
import es.api.analistock.service.UserService;


@RestController
public class FavoritesStocksUserController {

	private final FavoritesStocksUsersService favoritesStocksUsersService;

	
	public FavoritesStocksUserController(FavoritesStocksUsersService favoritesStocksUsersService) {
		this.favoritesStocksUsersService = favoritesStocksUsersService;
	}
	
	@GetMapping("/favorites-stocks")
	public ResponseEntity<?> getFavoritesStocks(@RequestParam Optional<String> idUser){
		
		String idUserString = idUser.orElseThrow(() -> new IllegalArgumentException("No se ha enviado el id del usuario"));
		
		Long id = Long.parseLong(idUserString);
		
		List<Stock> stocks = this.favoritesStocksUsersService.getFavoritesStocksUser(id);
		List<GetAllStocksResponse> response = stocks.stream().map(stock -> {
			return new GetAllStocksResponse(stock.getCompanyName(), stock.getCompanyTicket(), stock.getIdStock(), stock.getRiskScore());
		}).toList();
		
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/favorites-stocks/{idUser}/{idStock}")
	public ResponseEntity<?> isThisStockFavorite(@PathVariable("idUser") String idUserParam, @PathVariable("idStock") String idStockParam){
		
		Long idUser = Long.parseLong(idUserParam);
		Long idStock = Long.parseLong(idStockParam);
		
		
		FavoritesStocksUserId id = new FavoritesStocksUserId();
		id.setStock(idStock);
		id.setUser(idUser);
		
		
		boolean isFavoriteStock = this.favoritesStocksUsersService.isThisStockFavorite(id);
		
		return ResponseEntity.ok(Map.of("isFavoriteStock", isFavoriteStock)); 
		
	}
	
	@DeleteMapping("/favorites-stocks/delete/{idUser}/{idStock}")
	public ResponseEntity<?> deleteFavoriteStock(@PathVariable String idUser, @PathVariable String idStock){
		
		Long idUserLong = Long.parseLong(idUser);
		Long idStockLong = Long.parseLong(idStock);
		
		this.favoritesStocksUsersService.deleteFavoriteStock(idUserLong, idStockLong);
		return ResponseEntity.ok().body(Map.of("message", "Se ha eliminado de favoritos la acción con id: " + idStockLong));
		
	}
	
	@PostMapping("/favorites-stocks/create/{idUser}/{idStock}")
	public ResponseEntity<?> saveFavoriteStock(@PathVariable String idUser, @PathVariable String idStock){
		
		Long idUserLong = Long.parseLong(idUser);
		Long idStockLong = Long.parseLong(idStock);
		
		this.favoritesStocksUsersService.addFavorite(idUserLong, idStockLong);
		
		Map<String, Long> response = Map.of("idUser", idUserLong, "idStock", idStockLong);
		return ResponseEntity.status(201).body(response);
	}
	
}
