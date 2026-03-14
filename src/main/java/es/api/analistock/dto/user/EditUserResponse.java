package es.api.analistock.dto.user;

public record EditUserResponse(Long idUser, String username, String fullName,
							   String email, Integer age, String sex) {

}
