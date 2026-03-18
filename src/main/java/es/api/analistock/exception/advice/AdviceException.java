package es.api.analistock.exception.advice;

import java.util.List;

public class AdviceException extends RuntimeException{


	private static final long serialVersionUID = 1L;
	private List<String> messages;
	
	public AdviceException(List<String> messages) {
		this.messages = messages;
	}

	public List<String> getMessages() {
		return messages;
	}

	public void setMessages(List<String> messages) {
		this.messages = messages;
	}
	
	

}
