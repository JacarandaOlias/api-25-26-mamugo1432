package es.api.analistock.exception.author;

import java.util.List;

public class AuthorException extends RuntimeException{


	private static final long serialVersionUID = 1L;
	private List<String> messages;
	
	public AuthorException(List<String> messages) {
		this.messages = messages;
	}

	public List<String> getMessages() {
		return messages;
	}

	public void setMessages(List<String> messages) {
		this.messages = messages;
	}
	
	

}
