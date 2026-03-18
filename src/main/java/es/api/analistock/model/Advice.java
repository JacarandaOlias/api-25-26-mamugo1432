package es.api.analistock.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="Consejo")
public class Advice {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="idConsejo")
	private Long idAdvice;
	
	@Column(name="Frase")
	private String phrase;
	
	@Column(name="Fecha")
	private LocalDate date;
	
	@ManyToOne
	@JoinColumn(name="IdAutor")
	private Author author;

	public Long getIdAdvice() {
		return idAdvice;
	}

	public void setIdAdvice(Long idAdvice) {
		this.idAdvice = idAdvice;
	}

	public String getPhrase() {
		return phrase;
	}

	public void setPhrase(String phrase) {
		this.phrase = phrase;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public Author getAuthor() {
		return author;
	}

	public void setAuthor(Author author) {
		this.author = author;
	}
	
	
	
}
