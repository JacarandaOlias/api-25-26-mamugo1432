package es.api.analistock.exception.user;

import java.util.List;

public class UserNotFoundException extends RuntimeException{


	private static final long serialVersionUID = 1L;
	private List<String> messages;
	
	public UserNotFoundException(List<String> messages) {
		this.messages = messages;
	}

	public List<String> getMessages() {
		return messages;
	}

	public void setMessages(List<String> messages) {
		this.messages = messages;
	}
	
	

}
