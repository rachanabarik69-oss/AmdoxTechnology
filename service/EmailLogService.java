package com.TaskmanagementToolB_7.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.TaskmanagementToolB_7.DTO.EmailLogDTO;
import com.TaskmanagementToolB_7.entity.EmailLog;
import com.TaskmanagementToolB_7.repository.EmailLogRepository;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailLogService {

	@Autowired
	private EmailLogRepository emailRepo;
	
	@Autowired
	private JavaMailSender mailSender;
	
	public String sendEmail(EmailLogDTO email){
		
		boolean sentStatus = false;
		try {
			MimeMessage message= mailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(message,true);
			
			
			helper.setTo(email.getRecipientEmail());
			helper.setSubject(email.getSubject());
			helper.setText(email.getBody(),true);
			mailSender.send(message);
			
			sentStatus= true;
			
			
		} catch (MessagingException e) {
			sentStatus=false;
			
		}
		
		EmailLog log = new EmailLog(email.getRecipientEmail()
				,email.getSubject()
				,email.getBody()
				,sentStatus);
		
		emailRepo.save(log);
		
		return sentStatus ? "Email Sent SuccessFully":"Email Sending Failed"; 
	}
	
	public void sentResetPasswordEmail(String to,String token) {
		String resetLink= "http://localhost:8080/auth/reset=password?token="+token;
		
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(to);
		message.setSubject("Reset Your Password");
		message.setText("Click The Link to Reset Your Password:\n"+resetLink);
		
		mailSender.send(message);
	}
}
