package es.api.analistock.exception;

public class DatabaseException extends RuntimeException{

    private static final long serialVersionUID = 1L;

	public DatabaseException(String message, Throwable cause) {
        super(message, cause);
    }

	public DatabaseException() {
		// TODO Auto-generated constructor stub
	}
	
}
