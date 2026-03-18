package es.api.analistock.service;


import java.util.List;

import org.springframework.stereotype.Service;

import es.api.analistock.exception.author.AuthorNotFoundException;
import es.api.analistock.model.Author;
import es.api.analistock.repository.AuthorRepository;

@Service
public class AuthorService {

	private final AuthorRepository authorRepository;
	
	public AuthorService(AuthorRepository authorRepository) {
		this.authorRepository = authorRepository;
	}
	
	public Author findById(Long id) {
		return this.authorRepository.findById(id).orElseThrow(() -> new AuthorNotFoundException(List.of("No se ha encontrado el Autor con el id proporcionado")));
	}
}
