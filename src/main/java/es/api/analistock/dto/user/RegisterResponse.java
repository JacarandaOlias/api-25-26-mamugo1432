package es.api.analistock.dto.user;

public record RegisterResponse(String username, String fullName, String email, Integer age, String sex, String role) {

}
