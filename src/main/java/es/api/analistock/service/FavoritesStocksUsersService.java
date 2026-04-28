package es.api.analistock.service;

import es.api.analistock.repository.FavoritesStocksUserRepository;
import es.api.analistock.repository.StockRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import es.api.analistock.exception.FavoritesStocksUser.FavoriteStockNotFoundException;
import es.api.analistock.model.FavoritesStocksUser;
import es.api.analistock.model.FavoritesStocksUserId;
import es.api.analistock.model.Stock;
import es.api.analistock.model.User;

@Service
public class FavoritesStocksUsersService {

	private final FavoritesStocksUserRepository favoritesStocksUserRepository;
	private final StockRepository stockRepository;
	private final UserService userService;
	private final StockService stockService;
	private 
	
	 FavoritesStocksUsersService(FavoritesStocksUserRepository favoritesStocksUserRepository, StockRepository stockRepository, UserService userService, StockService stockService) {
		this.favoritesStocksUserRepository = favoritesStocksUserRepository;
		this.stockRepository = stockRepository;
		this.userService = userService;
		this.stockService = stockService;
	}
	
	public List<Stock> getFavoritesStocksUser(Long idUser) {
		
		this.userService.getUserById(idUser);
		
		List<Long> idStocks = this.favoritesStocksUserRepository.findIdFavoritesStocksUserLimit6(idUser);
		
		return idStocks.stream().map(id -> this.stockService.getStockById(id)).toList();
	}
	
	public FavoritesStocksUser addFavorite(Long idUser, Long idStock) {
		
		FavoritesStocksUser favoriteStock = new FavoritesStocksUser();
		
		Stock stock = this.stockService.getStockById(idStock);
		User user = this.userService.getUserById(idUser);
		
		favoriteStock.setStock(stock);
		favoriteStock.setUser(user);
		favoriteStock.setAddDate(LocalDateTime.now());
		
		return this.favoritesStocksUserRepository.save(favoriteStock);
	}
	
	private FavoritesStocksUser getById(FavoritesStocksUserId id) {
		return this.favoritesStocksUserRepository.findById(id).orElseThrow(() -> new FavoriteStockNotFoundException(
				List.of("No se ha encontrado entre las acciones favoritas del usuario con id: " + id.getUser() + " la acción con id: " + id.getStock())));
	}
	
	public boolean isThisStockFavorite(FavoritesStocksUserId id) {

		this.userService.getUserById(id.getUser());
		this.stockService.getStockById(id.getStock());
		
		Optional<FavoritesStocksUser> stockFavorite = this.favoritesStocksUserRepository.findById(id);
		return stockFavorite.isPresent();
	}
	
	public void deleteFavoriteStock(Long idUser, Long idStock) {
		
		
		FavoritesStocksUserId id = new FavoritesStocksUserId();
		
		id.setStock(idStock);
		id.setUser(idUser);
		
		this.getById(id);
		
		this.favoritesStocksUserRepository.deleteById(id);
	}
	
}
