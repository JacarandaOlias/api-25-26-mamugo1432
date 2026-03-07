package es.api.analistock.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import es.api.analistock.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

	public List<User> findByUsernameOrEmail(String username, String email);
	
	@Query(value = "SELECT * FROM Usuario u", nativeQuery = true)
	public List<User> getAllUsers();
	
	public List<User> findByUsername(String username);
	
	public List<User> findByEmail(String email);
}
