package es.api.analistock.dto.user;

public record UserDTO(Long idUser, String username, String fullName, String email, Integer age, String sex, String currentPassword, String newPassword) {

}
