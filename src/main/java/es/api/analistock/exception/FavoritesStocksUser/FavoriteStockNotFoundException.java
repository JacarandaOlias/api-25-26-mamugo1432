package es.api.analistock.exception.FavoritesStocksUser;

import java.util.List;

public class FavoriteStockNotFoundException extends RuntimeException{


	private static final long serialVersionUID = 1L;
	private List<String> messages;
	
	public FavoriteStockNotFoundException(List<String> messages) {
		this.messages = messages;
	}

	public List<String> getMessages() {
		return messages;
	}

	public void setMessages(List<String> messages) {
		this.messages = messages;
	}
	
	

}
