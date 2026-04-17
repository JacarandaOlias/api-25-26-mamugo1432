package es.api.analistock.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import es.api.analistock.dto.advice.UpsertAdviceRequest;
import es.api.analistock.exception.DatabaseException;
import es.api.analistock.exception.advice.AdviceException;
import es.api.analistock.exception.advice.AdviceNotFoundException;
import es.api.analistock.model.Advice;
import es.api.analistock.model.Author;
import es.api.analistock.model.User;
import es.api.analistock.repository.AdviceRepository;


@Service
public class AdviceService {

	private final AdviceRepository adviceRepository;
	private final AuthorService authorService;
	
	public AdviceService(AdviceRepository adviceRepository, AuthorService authorService) {
		this.adviceRepository = adviceRepository;
		this.authorService = authorService;
	}
	
	public Page<Advice> findAll(Integer pageNum, Integer pageSize) throws DatabaseException{
        try {
            Pageable pageable = PageRequest.of(pageNum -1, pageSize);
            return this.adviceRepository.findAll(pageable);
        } catch (Exception e) {
            throw new DatabaseException();
        }
    }
	
	private Advice findById(Long id) {
		return this.adviceRepository.findById(id).orElseThrow(() -> new AdviceNotFoundException(List.of("No se ha encontrado el consejo con ese id")));
	}
	
	public void deleteAdvice(Long id) {
		this.adviceRepository.deleteById(id);
	}
	
	
	
	public Advice editAdvice(Long id, UpsertAdviceRequest infoAdvice) {
		
		if(this.existsPrhaseInDB(infoAdvice.getPhrase())) {
			throw new AdviceException(List.of("La frase introducida ya existe en la base de datos"));
		}
		
		Advice advice = this.findById(id);
		Author author = this.authorService.findById(infoAdvice.getIdAuthor());
		
		advice.setPhrase(infoAdvice.getPhrase().trim());
		advice.setDate(infoAdvice.getDate());
		advice.setAuthor(author);
		return this.adviceRepository.save(advice);
	}
	
	public boolean existsPrhaseInDB(String phrase) {
		
		List<Advice> advices = this.adviceRepository.findByPhrase(phrase.trim());
		
		if(advices.size()>1) throw new AdviceException(List.of("Existe más de un registro para esa frase. Error de base de datos, porfavor contacte con el administrador"));
		
		return !advices.isEmpty();
	}
	
	public Advice createAdvice(UpsertAdviceRequest infoAdvice) {
		
		if(this.existsPrhaseInDB(infoAdvice.getPhrase())) {
			throw new AdviceException(List.of("La frase introducida ya existe en la base de datos"));
		}
		
		Author author = this.authorService.findById(infoAdvice.getIdAuthor());
		
		Advice advice = new Advice();
		advice.setPhrase(infoAdvice.getPhrase().trim());
		advice.setDate(infoAdvice.getDate());
		advice.setAuthor(author);
		return this.adviceRepository.save(advice);
	}
	
	
	
}
