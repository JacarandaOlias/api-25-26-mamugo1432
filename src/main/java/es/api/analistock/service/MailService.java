package es.api.analistock.service;

import org.springframework.stereotype.Service;

import com.resend.*;
import com.resend.services.emails.model.CreateEmailOptions;
import com.resend.services.emails.model.CreateEmailResponse;

@Service
public class MailService {

	public void sendEmail(String emailUser, String subject, String bodyEmail) throws Exception {
		
		Resend resend = new Resend(System.getenv("RESEND_API_KEY")); 
		
		CreateEmailOptions sendEmailRequest = CreateEmailOptions.builder()
                .from("mamugo1432@gmail.com")
                .to(emailUser)
                .subject(subject)
                .html(bodyEmail)
                .build();
	
	

    try {
        CreateEmailResponse data = resend.emails().send(sendEmailRequest);
    } catch (Exception e) {
        throw new Exception("Se ha producido un error al enviar el correo electrónico");
    }
}
}