package es.api.analistock.model;

import java.io.Serializable;
import java.util.Objects;

public class FavoritesStocksUsersId implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Long user;
	private Long stock;
	
	public Long getUser() {
		return user;
	}
	public void setUser(Long user) {
		this.user = user;
	}
	public Long getStock() {
		return stock;
	}
	public void setStock(Long stock) {
		this.stock = stock;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	@Override
	public int hashCode() {
		return Objects.hash(stock, user);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		FavoritesStocksUsersId other = (FavoritesStocksUsersId) obj;
		return Objects.equals(stock, other.stock) && Objects.equals(user, other.user);
	}
	
	
	
	

}
