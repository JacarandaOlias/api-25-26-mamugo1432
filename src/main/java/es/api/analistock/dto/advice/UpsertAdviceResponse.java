package es.api.analistock.dto.advice;

import java.time.LocalDate;

public record UpsertAdviceResponse(Long idAdvice, String phrase, LocalDate date, Long idAuthor) {

}
