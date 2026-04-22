package es.api.analistock.dto.advice;

import java.time.LocalDate;


public record GetAdvicesResponse(Long idAdvice, String phrase, LocalDate date, String nameAuthor, String jobAuthor, Long idAuthor) {

}
