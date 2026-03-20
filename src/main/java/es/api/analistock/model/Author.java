package es.api.analistock.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="Autores")
public class Author {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="idAuthor")
	private Long idAuthor;
	
	@Column(name="Nombre_Completo")
	private String fullName;
	
	@Column(name="Puesto_actual")
	private String job;
	
	@OneToMany(mappedBy = "author")
	List<Advice> advicesAuthor;
	
	@OneToMany(mappedBy="author")
	List<FavoritesAuthorsUser> authorsUser;

	public Long getIdAuthor() {
		return idAuthor;
	}

	public void setIdAuthor(Long idAuthor) {
		this.idAuthor = idAuthor;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getJob() {
		return job;
	}

	public void setJob(String job) {
		this.job = job;
	}

	public List<Advice> getAdvicesAuthor() {
		return advicesAuthor;
	}

	public void setAdvicesAuthor(List<Advice> advicesAuthor) {
		this.advicesAuthor = advicesAuthor;
	}

	public List<FavoritesAuthorsUser> getAuthorsUser() {
		return authorsUser;
	}

	public void setAuthorsUser(List<FavoritesAuthorsUser> authorsUser) {
		this.authorsUser = authorsUser;
	}
	
	
}
