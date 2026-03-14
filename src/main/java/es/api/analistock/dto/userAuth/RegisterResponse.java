package es.api.analistock.dto.userAuth;

public record RegisterResponse(String username, String fullName, String email, Integer age, String sex, String role) {

}
