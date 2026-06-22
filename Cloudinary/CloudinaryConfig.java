package com.TaskmanagementToolB_7.Cloudinary;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cloudinary.Cloudinary;



@Configuration
public class CloudinaryConfig {

	@Value("${cloudinary.cloud-name}")
	private String cloudName;
	
	@Value("${cloudinary.api-key}")
	private String key;
	
	@Value("${cloudinary.api-secret}")
	private String secret;
	
	@Bean
	public Cloudinary cloudinary() {
		
		Map<String, Object> config=new HashMap<>();
		config.put("des9wforv", cloudName);
		config.put("758547858768262", key);
		config.put("Yp3Bmbk6kiEtD-k2AE_pBW7p6_0", secret);
		
		return new Cloudinary(config);
		
	}
	
	
	
}
