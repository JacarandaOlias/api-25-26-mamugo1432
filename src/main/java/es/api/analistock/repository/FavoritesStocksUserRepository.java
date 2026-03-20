package es.api.analistock.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import es.api.analistock.model.FavoritesStocksUser;
import es.api.analistock.model.FavoritesStocksUserId;

public interface FavoritesStocksUserRepository extends JpaRepository<FavoritesStocksUser, FavoritesStocksUserId>{

}
