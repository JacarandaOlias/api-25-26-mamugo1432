package es.api.analistock.service;


import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import es.api.analistock.dto.author.UpsertAuthorRequest;
import es.api.analistock.exception.DatabaseException;
import es.api.analistock.exception.author.AuthorNotFoundException;
import es.api.analistock.model.Advice;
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
	
	public void deleteById(Long id) {
		 this.authorRepository.deleteById(id);
	}
	
	public Page<Author> findAll(Integer pageNum, Integer pageSize) throws DatabaseException{
        try {
            Pageable pageable = PageRequest.of(pageNum -1, pageSize);
            return this.authorRepository.findAll(pageable);
        } catch (Exception e) {
            throw new DatabaseException();
        }
    }
	
	public List<Author> findAllBulk(){
		return this.authorRepository.findAll();
	}
	
	public Author createAuthor(UpsertAuthorRequest infoAuthor) {
		Author author = new Author();
		author.setFullName(infoAuthor.fullName());
		author.setJob(infoAuthor.job());
		return this.authorRepository.save(author);
	}
	
	public Author editAuthor(Long id, UpsertAuthorRequest infoAuthorRequest) {
		
		Author author =this.findById(id);
		
		author.setFullName(infoAuthorRequest.fullName());
		author.setJob(infoAuthorRequest.job());
		return this.authorRepository.save(author);
	}
}
