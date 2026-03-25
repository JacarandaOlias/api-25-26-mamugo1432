package es.api.analistock.exception.stock;

import java.util.List;

public class StockException extends RuntimeException{


	private static final long serialVersionUID = 1L;
	private List<String> messages;
	
	public StockException(List<String> messages) {
		this.messages = messages;
	}

	public List<String> getMessages() {
		return messages;
	}

	public void setMessages(List<String> messages) {
		this.messages = messages;
	}
	
	

}
