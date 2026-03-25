package es.api.analistock.exception;

import java.time.format.DateTimeParseException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import es.api.analistock.exception.*;
import es.api.analistock.exception.FavoritesAuthorsUser.FavoriteAuthorsNotFoundException;
import es.api.analistock.exception.FavoritesStocksUser.FavoriteStockNotFoundException;
import es.api.analistock.exception.advice.AdviceException;
import es.api.analistock.exception.advice.AdviceNotFoundException;
import es.api.analistock.exception.author.AuthorException;
import es.api.analistock.exception.author.AuthorNotFoundException;
import es.api.analistock.exception.stock.StockException;
import es.api.analistock.exception.stock.StockNotFoundException;
import es.api.analistock.exception.user.UserException;
import es.api.analistock.exception.user.UserNotFoundException;

import org.springframework.web.bind.MissingRequestHeaderException;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	
	@ExceptionHandler({UsernameNotFoundException.class, BadCredentialsException.class})
    public ResponseEntity<ApiError> handleAuthenticationExceptions(UsernameNotFoundException ex,  HttpServletRequest request) {

        ApiError error = new ApiError(HttpStatus.BAD_REQUEST.value(),HttpStatus.BAD_REQUEST.getReasonPhrase(),
	            List.of("Credenciales incorrectas"),request.getRequestURI()
	    );
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
    }
	
		@ExceptionHandler(HttpMessageNotReadableException.class)
		public ResponseEntity<ApiError> handleJsonParseError(HttpMessageNotReadableException ex,  HttpServletRequest request) {
			
			String message = "El JSON enviado no es válido";
			   
			
			/*	Comprueba si una de las excepciones que provocan el error es DateTimeParseException, si es
			 * así, el mensaje de error es diferente.	*/
			
			if (ex.getCause().getCause() instanceof java.time.format.DateTimeParseException) {
			            message = "La fecha debe tener formato yyyy-MM-dd";
			        }
			 
			
		    ApiError error = new ApiError(HttpStatus.BAD_REQUEST.value(),HttpStatus.BAD_REQUEST.getReasonPhrase(),
		            List.of(message),request.getRequestURI()
		    );
		    
		    return ResponseEntity.badRequest().body(error);
		}
		
		
	@ExceptionHandler(UserException.class)
	public ResponseEntity<ApiError> handleUserException(UserException ex, HttpServletRequest request) {

			ApiError error = new ApiError(HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(),
					ex.getMessages(), request.getRequestURI());

			return ResponseEntity.badRequest().body(error);
		}
	
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<ApiError> handleUserNotFoundException(UserNotFoundException ex, HttpServletRequest request) {

			ApiError error = new ApiError(HttpStatus.NOT_FOUND.value(), HttpStatus.NOT_FOUND.getReasonPhrase(),
					ex.getMessages(), request.getRequestURI());

			return ResponseEntity.status(404).body(error);
		}
	
	@ExceptionHandler(StockException.class)
	public ResponseEntity<ApiError> handleStockException(StockException ex, HttpServletRequest request) {

			ApiError error = new ApiError(HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(),
					ex.getMessages(), request.getRequestURI());

			return ResponseEntity.badRequest().body(error);
		}
	
	@ExceptionHandler(StockNotFoundException.class)
	public ResponseEntity<ApiError> handleStockNotFoundException(StockNotFoundException ex, HttpServletRequest request) {

			ApiError error = new ApiError(HttpStatus.NOT_FOUND.value(), HttpStatus.NOT_FOUND.getReasonPhrase(),
					ex.getMessages(), request.getRequestURI());

			return ResponseEntity.status(404).body(error);
		}
	
	@ExceptionHandler(FavoriteStockNotFoundException.class)
	public ResponseEntity<ApiError> handleFavoriteStockNotFoundException(FavoriteStockNotFoundException ex, HttpServletRequest request) {

			ApiError error = new ApiError(HttpStatus.NOT_FOUND.value(), HttpStatus.NOT_FOUND.getReasonPhrase(),
					ex.getMessages(), request.getRequestURI());

			return ResponseEntity.status(404).body(error);
		}
	
	@ExceptionHandler(FavoriteAuthorsNotFoundException.class)
	public ResponseEntity<ApiError> handleFavoriteAuthorsNotFoundException(FavoriteAuthorsNotFoundException ex, HttpServletRequest request) {

			ApiError error = new ApiError(HttpStatus.NOT_FOUND.value(), HttpStatus.NOT_FOUND.getReasonPhrase(),
					ex.getMessages(), request.getRequestURI());

			return ResponseEntity.status(404).body(error);
		}
	
	
	
	@ExceptionHandler(AdviceException.class)
	public ResponseEntity<ApiError> handleAdviceException(AdviceException ex, HttpServletRequest request) {

			ApiError error = new ApiError(HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(),
					ex.getMessages(), request.getRequestURI());

			return ResponseEntity.badRequest().body(error);
		}
	
	@ExceptionHandler(AdviceNotFoundException.class)
	public ResponseEntity<ApiError> handleAdviceNotFoundException(AdviceNotFoundException ex, HttpServletRequest request) {

			ApiError error = new ApiError(HttpStatus.NOT_FOUND.value(), HttpStatus.NOT_FOUND.getReasonPhrase(),
					ex.getMessages(), request.getRequestURI());

			return ResponseEntity.status(404).body(error);
		}
	
	@ExceptionHandler(AuthorException.class)
	public ResponseEntity<ApiError> handleAuthorException(AuthorException ex, HttpServletRequest request) {

			ApiError error = new ApiError(HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(),
					ex.getMessages(), request.getRequestURI());

			return ResponseEntity.badRequest().body(error);
		}
	
	@ExceptionHandler(AuthorNotFoundException.class)
	public ResponseEntity<ApiError> handleAuthorNotFoundException(AuthorNotFoundException ex, HttpServletRequest request) {

			ApiError error = new ApiError(HttpStatus.NOT_FOUND.value(), HttpStatus.NOT_FOUND.getReasonPhrase(),
					ex.getMessages(), request.getRequestURI());

			return ResponseEntity.status(404).body(error);
		}
	
	
	@ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	public ResponseEntity<ApiError> handleHttpRequestMethodNotSupportedException(HttpRequestMethodNotSupportedException ex, HttpServletRequest request) {

		ApiError error = new ApiError(HttpStatus.METHOD_NOT_ALLOWED.value(), HttpStatus.METHOD_NOT_ALLOWED.getReasonPhrase(),
				List.of("Método HTTP no soportado para este endpoint."), request.getRequestURI());

		return ResponseEntity.status(405).body(error);
	}

	@ExceptionHandler(MissingRequestHeaderException.class)
	public ResponseEntity<ApiError> handleMissingRequestHeaderException(MissingRequestHeaderException ex, HttpServletRequest request) {

		ApiError error = new ApiError(HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(),
				List.of(ex.getMessage()), request.getRequestURI());

		return ResponseEntity.badRequest().body(error);
	}


	@ExceptionHandler(DatabaseException.class)
	public ResponseEntity<ApiError> handleDatabase(DatabaseException ex, HttpServletRequest request) {

		ApiError error = new ApiError(HttpStatus.INTERNAL_SERVER_ERROR.value(),
				HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(), List.of("Error de acceso a datos. Inténtelo más tarde."),
				request.getRequestURI());

		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ApiError> handleIllegalArgument(IllegalArgumentException ex, HttpServletRequest request) {

		ApiError error = new ApiError(HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(),
				List.of("Datos inválidos: " + ex.getMessage()), request.getRequestURI());

		return ResponseEntity.badRequest().body(error);
	}
	
	@ExceptionHandler(NumberFormatException.class)
	public ResponseEntity<ApiError> handleNumberFormatException(NumberFormatException ex, HttpServletRequest request) {

		ApiError error = new ApiError(HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(),
				List.of("Error al parsear los datos a tipo numérico"), request.getRequestURI());

		return ResponseEntity.badRequest().body(error);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiError> handleGeneral(Exception ex, HttpServletRequest request) {

		ApiError error = new ApiError(HttpStatus.INTERNAL_SERVER_ERROR.value(),
				HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(), List.of("Error interno del servidor", ex.getClass().toString()),
				request.getRequestURI());

		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	}
}