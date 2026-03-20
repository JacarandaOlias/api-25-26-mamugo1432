package es.api.analistock.service;

import java.util.List;

import es.api.analistock.repository.FavoritesAuthorsUserRepository;

public class FavoritesAuthorsUserService {

	private final FavoritesAuthorsUserRepository favoritesAuthorsUserRepository;
	
	public FavoritesAuthorsUserService(FavoritesAuthorsUserRepository favoritesAuthorsUserRepository) {
		this.favoritesAuthorsUserRepository = favoritesAuthorsUserRepository;
	}
	
	public List<String> favoritesAuthorsUser(Long idUser){
		return this.favoritesAuthorsUserRepository.findByUser(idUser)
				.stream().map(f -> f.getAuthor().getFullName()).toList();
	}
	
}
