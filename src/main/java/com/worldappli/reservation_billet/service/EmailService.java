package com.worldappli.reservation_billet.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
	
	@Autowired
	private JavaMailSender mailSender;

	/** La première adresse sert aux liens des e-mails. */
	@Value("${app.frontend.url}")
	private List<String> frontendUrls;
	
	public void sendVerificationEmail(String to, String token) {
        String subject = "Vérification de votre email";
        String verificationUrl = frontendUrls.get(0) + "/verification?token=" + token;
        String text = "Cliquez sur ce lien pour activer votre compte : " + verificationUrl;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        message.setFrom("contact@worldappli.com");

        mailSender.send(message);
    }
	
	public void sendVerificationEmailComp(String to, String token) {
        String subject = "Vérification de votre email";
        String verificationUrl = frontendUrls.get(0) + "/c/verification?token=" + token;
        String text = "Cliquez sur ce lien pour activer votre compte : " + verificationUrl;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        message.setFrom("contact@worldappli.com");

        mailSender.send(message);
    }
}
