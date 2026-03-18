package es.api.analistock.exception.author;

import java.util.List;

public class AuthorNotFoundException extends RuntimeException{


	private static final long serialVersionUID = 1L;
	private List<String> messages;
	
	public AuthorNotFoundException(List<String> messages) {
		this.messages = messages;
	}

	public List<String> getMessages() {
		return messages;
	}

	public void setMessages(List<String> messages) {
		this.messages = messages;
	}
	
	

}
