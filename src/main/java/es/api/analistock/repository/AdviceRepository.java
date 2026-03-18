package es.api.analistock.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import es.api.analistock.model.Advice;

public interface AdviceRepository extends JpaRepository<Advice, Long>{

	public List<Advice> findByPhrase(String Prhase);
	
}
