package es.api.analistock.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import es.api.analistock.model.FavoritesAuthorsUser;
import es.api.analistock.model.FavoritesAuthorsUserId;

public interface FavoritesAuthorsUserRepository extends JpaRepository<FavoritesAuthorsUser, FavoritesAuthorsUserId>{

	public List<FavoritesAuthorsUser>findByUser(Long user);
	
}
