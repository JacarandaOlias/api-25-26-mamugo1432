package es.api.analistock.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import es.api.analistock.exception.FavoritesAuthorsUser.FavoriteAuthorsNotFoundException;
import es.api.analistock.model.Author;
import es.api.analistock.model.FavoritesAuthorsUser;
import es.api.analistock.model.FavoritesAuthorsUserId;
import es.api.analistock.model.User;
import es.api.analistock.repository.AuthorRepository;
import es.api.analistock.repository.FavoritesAuthorsUserRepository;

@Service
public class FavoritesAuthorsUserService {

	private final FavoritesAuthorsUserRepository favoritesAuthorsUserRepository;
	private final UserService userService;
	private final AuthorRepository authorRepository;
	private final AuthorService authorService;
	
	public FavoritesAuthorsUserService(FavoritesAuthorsUserRepository favoritesAuthorsUserRepository,
			UserService userService, AuthorRepository authorRepository, AuthorService authorService) {
		
		this.favoritesAuthorsUserRepository = favoritesAuthorsUserRepository;
		this.userService = userService;
		this.authorRepository = authorRepository;
		this.authorService = authorService;
	}
	
	public List<Author> getFavoritesAuthorsUser(Long idUser) {
		
		this.userService.getUserById(idUser);
		
		List<Long> idAuthors = this.favoritesAuthorsUserRepository.getIdFavoritesAuthorsLimit4(idUser);
		
		return idAuthors.stream().map(id -> this.authorService.findById(id)).toList();
	}
	
	private FavoritesAuthorsUser getById(FavoritesAuthorsUserId id) {
		return this.favoritesAuthorsUserRepository.findById(id).orElseThrow(() -> new FavoriteAuthorsNotFoundException(
				List.of("No se ha encontrado entre los autores favoritos del usuario con id: " + id.getUser() + " el autor con id: " + id.getAuthor())));
	}
	
	public void deleteFavoriteAuthor(Long idUser, Long idAuthor) {
		
		
	FavoritesAuthorsUserId id = new FavoritesAuthorsUserId();
		
		id.setAuthor(idAuthor);
		id.setUser(idUser);
		
		this.getById(id);
		
		this.favoritesAuthorsUserRepository.deleteById(id);
	}
	
	public FavoritesAuthorsUser addFavorite(Long idUser, Long idAuthor) {
		
		FavoritesAuthorsUser favoriteAuthor = new FavoritesAuthorsUser();
		
		User user = this.userService.getUserById(idUser);
		Author author = this.authorService.findById(idAuthor);
		
		favoriteAuthor.setAuthor(author);
		favoriteAuthor.setUser(user);
		favoriteAuthor.setAddingDate(LocalDateTime.now());
		
		return this.favoritesAuthorsUserRepository.save(favoriteAuthor);
	}
	
}
