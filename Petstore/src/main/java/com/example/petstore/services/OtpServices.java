//package com.example.petstore.services;
//
//import java.util.HashMap;
//import java.util.Map;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.mail.SimpleMailMessage;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.stereotype.Service;
//
//@Service
//public class OtpServices {
//	
//	@Autowired
//	private JavaMailSender mailsender;
//	private Map<String, String> otpStorage =new HashMap<String, String>();
//	
//	public String sendOtp(String email) {
//		
//		String otp=generateOtp();
//		otpStorage.put(email, otp);
//		SimpleMailMessage message = new SimpleMailMessage();
//		message.setTo(email);
//		message.setSubject("Your otp code");
//		message.setText("Your Otp is: "+otp);
//		
//		System.out.println("Otp send :"+otp +" "+email);
//		mailsender.send(message);
//		
//		return "Otp send successfully!";
//		
//	}
//	
//	private String generateOtp() {
//		int otp = (int)(Math.random()*9000)+1000;
//		return String.valueOf(otp);
//	}
//
//	public boolean verifyOtp(String email, String otpValue) {
//		// TODO Auto-generated method stub
//		String storedOtp = otpStorage.get(email);
//		
//		if(storedOtp != null && storedOtp.equals(otpValue)) {
//			otpStorage.remove(email);
//			return true;
//		}
//		return false;
//	}
//
//}







package com.example.petstore.services;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.MimeMessageHelper;

@Service
public class OtpServices {
	
	@Autowired
	private JavaMailSender mailsender;
	
	private Map<String, String> otpStorage = new HashMap<>();

	public String sendOtp(String email) {
		
		String otp = generateOtp();
		otpStorage.put(email, otp);

		try {
			// 🔥 HTML MAIL START
			MimeMessage message = mailsender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(message, true);

			helper.setTo(email);
			helper.setSubject("Your OTP Code");

			String body = "<div style='font-family:Arial;padding:20px;background:#f4f4f4;'>"
					+ "<div style='max-width:600px;margin:auto;background:white;padding:20px;border-radius:10px;text-align:center;'>"
					+ "<h2 style='color:#ef4444;'>OTP Verification</h2>"
					+ "<p>Your OTP is:</p>"
					+ "<h1 style='letter-spacing:5px;color:#3b82f6;'>" + otp + "</h1>"
					+ "<p>This OTP is valid for 5 minutes</p>"
					+ "<hr/>"
					+ "<p style='font-size:12px;color:gray;'>Do not share this OTP</p>"
					+ "</div></div>";

			helper.setText(body, true); // ✅ HTML enable

			mailsender.send(message);
			// 🔥 HTML MAIL END

		} catch (Exception e) {
			e.printStackTrace();
		}

		System.out.println("Otp send :" + otp + " " + email);

		return "Otp sent successfully!";
	}
	
	private String generateOtp() {
		int otp = (int)(Math.random() * 9000) + 1000;
		return String.valueOf(otp);
	}

	public boolean verifyOtp(String email, String otpValue) {
		String storedOtp = otpStorage.get(email);
		
		if (storedOtp != null && storedOtp.equals(otpValue)) {
			otpStorage.remove(email);
			return true;
		}
		return false;
	}
}
