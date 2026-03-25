package es.api.analistock.exception.FavoritesAuthorsUser;

import java.util.List;

public class FavoriteAuthorsNotFoundException extends RuntimeException{


	private static final long serialVersionUID = 1L;
	private List<String> messages;
	
	public FavoriteAuthorsNotFoundException(List<String> messages) {
		this.messages = messages;
	}

	public List<String> getMessages() {
		return messages;
	}

	public void setMessages(List<String> messages) {
		this.messages = messages;
	}
	
	

}
