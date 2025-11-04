package ca.sheridancollege.oladega.emails;


import java.util.ArrayList;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import ca.sheridancollege.oladega.bean.Police;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class EmailServiceImpl {
	
	private JavaMailSender emailSender;
	private TemplateEngine templateEngine;
	
	public void sentSimpleMessage(String to,String subject, String body) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(to);
		message.setSubject(subject);
		message.setText(body);
		emailSender.send(message);
	}
	
	
	public void sendMailWithInline(String name, String messageBody,ArrayList<Police> police,String to, String subject)throws MessagingException 
	{
		// Prepare the evaluation context
		Context ctx = new Context();
		ctx.setVariable("name", name);
		ctx.setVariable("message", messageBody);
		ctx.setVariable("police", police);
		
		// Prepare message using a Spring helper
		String htmlContent = this.templateEngine.process("emailTemplate.html", ctx);
	   MimeMessage mimeMessage =this.emailSender.createMimeMessage();
		 MimeMessageHelper message =new MimeMessageHelper(mimeMessage, true, "UTF-8");
		message.setTo(to);
		message.setSubject(subject);
		message.setText(htmlContent,true);
		emailSender.send(mimeMessage);
	
	}

}
