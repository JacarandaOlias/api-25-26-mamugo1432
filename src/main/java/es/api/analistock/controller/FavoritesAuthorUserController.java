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

import es.api.analistock.dto.favoritesAuthors.GetFavoritesAuthors;
import es.api.analistock.dto.favoritesStocks.GetFavoritesStocks;
import es.api.analistock.model.Author;
import es.api.analistock.model.FavoritesStocksUser;
import es.api.analistock.model.Stock;
import es.api.analistock.service.FavoritesAuthorsUserService;
import es.api.analistock.service.FavoritesStocksUsersService;


@RestController
public class FavoritesAuthorUserController {

	private final FavoritesAuthorsUserService favoritesAuthorsUserService;
	
	public FavoritesAuthorUserController(FavoritesAuthorsUserService favoritesStocksUsersService) {
		this.favoritesAuthorsUserService = favoritesStocksUsersService;
	}
	
	@GetMapping("/favorites-authors")
	public ResponseEntity<?> getFavoritesAuthors(@RequestParam Optional<String> idUser){
		
		String idUserString = idUser.orElseThrow(() -> new IllegalArgumentException("No se ha enviado el id del usuario"));
		
		Long id = Long.parseLong(idUserString);
		
		List<Author> authors = this.favoritesAuthorsUserService.getFavoritesAuthorsUser(id);
		List<GetFavoritesAuthors> response = authors.stream().map(author -> {
			return new GetFavoritesAuthors(author.getIdAuthor(), author.getFullName());
		}).toList();
		
		return ResponseEntity.ok(response);
	}
	
	@DeleteMapping("/favorites-authors/delete/{idUser}/{idAuthor}")
	public ResponseEntity<?> deleteFavoriteStock(@PathVariable String idUser, @PathVariable String idAuthor){
		
		Long idUserLong = Long.parseLong(idUser);
		Long idAuthorLong = Long.parseLong(idAuthor);
		
		this.favoritesAuthorsUserService.deleteFavoriteAuthor(idUserLong, idAuthorLong);
		return ResponseEntity.ok().body(Map.of("message", "Se ha eliminado de favoritos el autor con id: " + idAuthorLong));
		
	}
	
	@PostMapping("/favorites-authors/create/{idUser}/{idAuthor}")
	public ResponseEntity<?> saveFavoriteStock(@PathVariable String idUser, @PathVariable String idAuthor){
		
		Long idUserLong = Long.parseLong(idUser);
		Long idAuthorLong = Long.parseLong(idAuthor);
		
		this.favoritesAuthorsUserService.addFavorite(idUserLong, idAuthorLong);
		
		Map<String, Long> response = Map.of("idUser", idUserLong, "idAuthor", idAuthorLong);
		return ResponseEntity.status(201).body(response);
	}
	
}
