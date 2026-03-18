package es.api.analistock.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import es.api.analistock.model.Author;

public interface AuthorRepository extends JpaRepository<Author, Long> {

}
