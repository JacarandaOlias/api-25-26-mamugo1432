package es.api.analistock.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import es.api.analistock.model.FavoritesStocksUser;
import es.api.analistock.model.FavoritesStocksUserId;

public interface FavoritesStocksUserRepository extends JpaRepository<FavoritesStocksUser, FavoritesStocksUserId>{

	
	@Query(value = "SELECT af.idAccion FROM AccionesFavoritas af WHERE af.idUsuario = :idUser ORDER BY af.FechaAñadido LIMIT 7", nativeQuery=true)
	public List<Long> findIdFavoritesStocksUserLimit7(Long idUser);
	
}
