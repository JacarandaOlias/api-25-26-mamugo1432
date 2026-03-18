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
@Table(name="AccionesFavoritas")
@IdClass(FavoritesStocksUsersId.class)
public class FavoritesStocksUser {

	@Id
	@ManyToOne
	@JoinColumn(name="IdUsuario")
	private User user;
	
	@Id
	@ManyToOne
	@JoinColumn(name="IdAccion")
	private Stock stock;
	
	@Column(name="FechaAñadido")
	private LocalDateTime addDate;

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Stock getStock() {
		return stock;
	}

	public void setStock(Stock stock) {
		this.stock = stock;
	}

	public LocalDateTime getAddDate() {
		return addDate;
	}

	public void setAddDate(LocalDateTime addDate) {
		this.addDate = addDate;
	}
	
	
}
