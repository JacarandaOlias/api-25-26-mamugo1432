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
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;


@RestController
@Tag(name = "Acciones favoritas", description = "Operaciones para gestionar las acciones favoritas de los usuarios.")
public class FavoritesStocksUserController {

	private final FavoritesStocksUsersService favoritesStocksUsersService;

	
	public FavoritesStocksUserController(FavoritesStocksUsersService favoritesStocksUsersService) {
		this.favoritesStocksUsersService = favoritesStocksUsersService;
	}
	
	@GetMapping("/favorites-stocks")
	@Operation(summary = "Obtener las primeras 7 acciones favoritas de usuario ordenadas por fecha añadido.",
	description = "Devuelve las primeras 7 acciones favoritas de usuario ordenadas por fecha añadido del usuario que le indiquemos por parámetro")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Usuarios devueltos con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> getFavoritesStocks(@Parameter(description = "Id del usuario",
			example = "1",
			required = true)@RequestParam Optional<String> idUser){
		
		String idUserString = idUser.orElseThrow(() -> new IllegalArgumentException("No se ha enviado el id del usuario"));
		
		Long id = Long.parseLong(idUserString);
		
		List<Stock> stocks = this.favoritesStocksUsersService.getFavoritesStocksUser(id);
		List<GetAllStocksResponse> response = stocks.stream().map(stock -> {
			return new GetAllStocksResponse(stock.getCompanyName(), stock.getCompanyTicket(), stock.getIdStock(), stock.getRiskScore());
		}).toList();
		
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/favorites-stocks/{idUser}/{idStock}")
	@Operation(summary = "Comprobación de si una acción es favorita",
	description = "Este endpoint comprueba si una acción cuyo id ha sido pasado por parámetros está marcada como acción favorita por el usurio cuyo id es pasado por parámetros")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Comprobación de si la acción es favorita es devuelto con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> isThisStockFavorite(@Parameter(description = "Id del usuario",
			example = "1",
			required = true)@PathVariable("idUser") String idUserParam,
			
			@Parameter(description = "Id de la acción",
			example = "2",
			required = true)@PathVariable("idStock") String idStockParam){
		
		Long idUser = Long.parseLong(idUserParam);
		Long idStock = Long.parseLong(idStockParam);
		
		
		FavoritesStocksUserId id = new FavoritesStocksUserId();
		id.setStock(idStock);
		id.setUser(idUser);
		
		
		boolean isFavoriteStock = this.favoritesStocksUsersService.isThisStockFavorite(id);
		
		return ResponseEntity.ok(Map.of("isFavoriteStock", isFavoriteStock)); 
		
	}
	
	@DeleteMapping("/favorites-stocks/delete/{idUser}/{idStock}")
	@Operation(summary = "Eliminación de una acción favorita",
	description = "Este endpoint elimina de la base de datos la acción favorita, cuyo id es pasado por parámetro, del usuario cuyo id también es pasado por parámetro")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Usuario eliminado con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "403", description = "Rol del usuario no válido"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> deleteFavoriteStock(@Parameter(description = "Id del usuario",
			example = "118",
			required = true)@PathVariable String idUser,
			
			@Parameter(description = "Id de la acción",
			example = "2",
			required = true)@PathVariable String idStock){
		
		Long idUserLong = Long.parseLong(idUser);
		Long idStockLong = Long.parseLong(idStock);
		
		this.favoritesStocksUsersService.deleteFavoriteStock(idUserLong, idStockLong);
		return ResponseEntity.ok().body(Map.of("message", "Se ha eliminado de favoritos la acción con id: " + idStockLong));
		
	}
	
	@PostMapping("/favorites-stocks/create/{idUser}/{idStock}")
	@Operation(summary = "Registro de un acción favorita",
	description = "Este endpoint registra una acción favorita cuyo id viene por parámetro a un usuario cuyo id también viene por parámetro") 
	@ApiResponses(value = {
			@ApiResponse(responseCode = "201", description = "Acción favorita registrada con éxito"),
			@ApiResponse(responseCode = "400", description = "Petición no válida"),
			@ApiResponse(responseCode = "401", description = "Usuario no autenticado"),
			@ApiResponse(responseCode = "403", description = "Rol del usuario no válido"),
			@ApiResponse(responseCode = "405", description = "Método no soportado"), 
			@ApiResponse(responseCode = "500", description = "Error interno del servidor")
			})
	public ResponseEntity<?> saveFavoriteStock(@Parameter(description = "Id del usuario",
			example = "118",
			required = true)@PathVariable String idUser, 
			
			@Parameter(description = "Id de la acción",
			example = "2",
			required = true)@PathVariable String idStock){
		
		Long idUserLong = Long.parseLong(idUser);
		Long idStockLong = Long.parseLong(idStock);
		
		this.favoritesStocksUsersService.addFavorite(idUserLong, idStockLong);
		
		Map<String, Long> response = Map.of("idUser", idUserLong, "idStock", idStockLong);
		return ResponseEntity.status(201).body(response);
	}
	
}
