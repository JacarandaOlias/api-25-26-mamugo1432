package es.api.analistock.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import es.api.analistock.model.FavoritesAuthorsUser;
import es.api.analistock.model.FavoritesAuthorsUserId;

public interface FavoritesAuthorsUserRepository extends JpaRepository<FavoritesAuthorsUser, FavoritesAuthorsUserId>{

	@Query(value = "SELECT af.idAutor FROM AutoresFavoritosUsuario af WHERE af.idUsuario = :idUser ORDER BY af.FechaAñadido DESC LIMIT 4", nativeQuery=true)
	public List<Long> getIdFavoritesAuthorsLimit4(Long idUser);
}
