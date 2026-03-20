package es.api.analistock.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import es.api.analistock.model.Stock;

public interface StockRepository extends JpaRepository<Stock, Long>{

}
