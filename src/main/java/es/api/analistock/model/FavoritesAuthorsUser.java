package es.api.analistock.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="AutoresFavoritosUsuario")
@IdClass(FavoritesAuthorsUserId.class)
public class FavoritesAuthorsUser {

	@Id
	@ManyToOne
	@JoinColumn(name="IdUsuario")
	private User user;
	
	@Id
	@ManyToOne
	@JoinColumn(name="IdAutor")
	private Author author;

	@Column(name="FechaAñadido")
	private LocalDateTime addingDate;
	
	
	public LocalDateTime getAddingDate() {
		return addingDate;
	}

	public void setAddingDate(LocalDateTime addingDate) {
		this.addingDate = addingDate;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Author getAuthor() {
		return author;
	}

	public void setAuthor(Author author) {
		this.author = author;
	}
	
	
}
