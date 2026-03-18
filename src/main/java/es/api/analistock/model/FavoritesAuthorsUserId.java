package es.api.analistock.model;

import java.io.Serializable;
import java.util.Objects;

public class FavoritesAuthorsUserId implements Serializable {

	private Long user;
	private Long author;
	private static final long serialVersionUID = 1L;
	
	public Long getUser() {
		return user;
	}
	public void setUser(Long user) {
		this.user = user;
	}
	public Long getAuthor() {
		return author;
	}
	public void setAuthor(Long author) {
		this.author = author;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	@Override
	public int hashCode() {
		return Objects.hash(author, user);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		FavoritesAuthorsUserId other = (FavoritesAuthorsUserId) obj;
		return Objects.equals(author, other.author) && Objects.equals(user, other.user);
	}

	
	
}
