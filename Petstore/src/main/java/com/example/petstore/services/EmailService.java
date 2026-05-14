//package com.example.petstore.services;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.mail.SimpleMailMessage;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.stereotype.Service;
//
//@Service
//
//public class EmailService {
//	
//	@Autowired private JavaMailSender mailsender;
//	
//	public void sendEmail(String toemail, String subject , String msg)
//	{
//		SimpleMailMessage mailmessage = new SimpleMailMessage();
//		mailmessage.setTo(toemail);
//		mailmessage.setFrom("saurabhchakor949@gmail.com");
//		mailmessage.setSubject(subject);
//		mailmessage.setText(msg);
//		mailsender.send(mailmessage);
//	}
//
//}




package com.example.petstore.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {
	
	@Autowired 
	private JavaMailSender mailsender;
	
	public void sendEmail(String toemail, String subject, String msg)
	{
		try {
			MimeMessage mailmessage = mailsender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(mailmessage, true);

			helper.setTo(toemail);
			helper.setFrom("saurabhchakor949@gmail.com");
			helper.setSubject(subject);

			// ✅ THIS LINE IS IMPORTANT (HTML enable)
			helper.setText(msg, true);

			mailsender.send(mailmessage);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
