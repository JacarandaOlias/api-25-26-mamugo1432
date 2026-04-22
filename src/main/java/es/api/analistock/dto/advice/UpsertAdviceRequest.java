package es.api.analistock.dto.advice;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

public class UpsertAdviceRequest {
	
	@JsonProperty("phrase")
	@NotBlank(message="La cita no puede ni ser nula, ni estar vacía")
	String phrase;
	
	@JsonProperty("date")
	@NotNull(message="La fecha introducida no puede ser nula")
	@PastOrPresent(message="La fecha no puede ser mayor al día de hoy")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	LocalDate date;

	 @JsonProperty("idAuthor") 
	@NotNull(message="El id del autor no puede ser nulo")
	@Min(value = 1, message="El id del autor tiene que ser mayor o igual a 1")
	Long idAuthor;

	public UpsertAdviceRequest() {}
	
	public UpsertAdviceRequest(String phrase, LocalDate date, Long idAuthor) {
		this.phrase = phrase;
		this.date=date;
		this.idAuthor=idAuthor;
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

	public Long getIdAuthor() {
		return idAuthor;
	}

	public void setIdAuthor(Long idAuthor) {
		this.idAuthor = idAuthor;
	}
	
	

}
