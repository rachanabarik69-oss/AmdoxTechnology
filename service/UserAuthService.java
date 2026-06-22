package com.TaskmanagementToolB_7.service;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.TaskmanagementToolB_7.DTO.AuthResponseDTO;
import com.TaskmanagementToolB_7.DTO.LoginRequestDTO;
import com.TaskmanagementToolB_7.DTO.RegisterRequestDTO;
import com.TaskmanagementToolB_7.Security.JWTUtil;
import com.TaskmanagementToolB_7.Security.TokenBlockService;
import com.TaskmanagementToolB_7.entity.UserAuth;
import com.TaskmanagementToolB_7.repository.UserAuthrepository;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class UserAuthService {

	@Autowired
	private UserAuthrepository userRepo;
	
	@Autowired
	private JWTUtil jwtUtil;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private EmailLogService emailService;
	
	@Autowired
	private TokenBlockService tokenBlock;
	
	public AuthResponseDTO register(RegisterRequestDTO register) {
		
		Optional<UserAuth>exist= userRepo.findByUserOfficialEmail(register.getUserOfficialEmail());
		if(exist.isPresent()) {
			throw new RuntimeException("\"User already exist\"");
		}
		
		UserAuth user = new UserAuth();
		
		user.setUserName(register.getUsername());
		user.setUserOfficialEmail(register.getUserOfficialEmail());
		user.setPassword(passwordEncoder.encode(register.getPassword()));
		user.setRole(register.getRole());
		
		userRepo.save(user);
		
		String token = jwtUtil.generateToken(user);
		return new AuthResponseDTO(token, "user registered successfully");
		}
	public String login(LoginRequestDTO login) {
		UserAuth user = userRepo.findByUserOfficialEmail(login.getUserOfficialEmail())
				.orElseThrow(()-> new RuntimeException("User not Found "));
		
		if(!passwordEncoder.matches(login.getPassword(), user.getPassword())) {
			throw new RuntimeException("invalid Credential");
		}
		return jwtUtil.generateToken(user);
		}
	
	public void forgotPassword(String email) {
		
		UserAuth user= userRepo.findByUserOfficialEmail(email)
				.orElseThrow(()-> new RuntimeException("User not found"));
		
		String token= UUID.randomUUID().toString();
		
		user.setResetToken(token);
		user.setResetTokenExpire(new Date(System.currentTimeMillis()+10*60*1000));
		
		userRepo.save(user);
		
		emailService.sentResetPasswordEmail(email, token);
		
		
	}
	
	public void resetPassword(String Token,String newPassword) {
		
		UserAuth user= userRepo.findByResetToken(Token)
				.orElseThrow(()-> new RuntimeException("Invalid Token"));
		
		if(user.getResetTokenExpire().before(new Date())) {
			throw new RuntimeException("Token got Expired");
		}
		
		user.setPassword(passwordEncoder.encode(newPassword));
		user.setResetToken(null);
        user.setResetTokenExpire(null);
        
        userRepo.save(user);
	}
	
	public String logout(HttpServletRequest request) {
		String header = request.getHeader("Authorization");
		String token = jwtUtil.extractToken(header);
	
		if(token!=null) {
			tokenBlock.blockListToken(token);
			
		}
		return "Logged Out Successfully";
	}
}
