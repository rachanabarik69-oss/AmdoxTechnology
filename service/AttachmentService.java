package com.TaskmanagementToolB_7.service;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.TaskmanagementToolB_7.entity.Attachment;
import com.TaskmanagementToolB_7.repository.AttachmentRepository;
import com.cloudinary.Cloudinary;

@Service
public class AttachmentService {

	@Autowired
	private AttachmentRepository attachmentRepo;
	
	@Autowired
	private Cloudinary cloudinary;
	
	
	public Attachment upload(Long issueId,MultipartFile file,String uploadedBy) {
		validateFile(file);
		try {
			Map<String, Object>uploadOption=new HashMap<>();
			uploadOption.put("resource-type", "auto");
			
			Map uploadResult=cloudinary.uploader().upload(file.getBytes(), uploadOption);
			
			Attachment att = new Attachment();
			
			att.setIssueId(issueId);
			att.setFileName(file.getOriginalFilename());
			att.setFileContentType(file.getContentType());
			att.setSizeBytes(file.getSize());
			att.setCloudinaryId(uploadResult.get("cloudinary_id").toString());
            att.setStoragePath(uploadResult.get("cloudinary_id").toString());
            
            return attachmentRepo.save(att);
            
			
		} catch (Exception e) {
			throw new RuntimeException("/file upload failed");
			
		}
	}
	public List<Attachment>getFileByIssueId(Long issueId){
		return attachmentRepo.findByIssueId(issueId);
	}
	
	public Attachment getFileById(Long id) {
		return attachmentRepo.findById(id).orElseThrow(()->new RuntimeException("File Not Found"));
		
	}
	
	public void delete(Long id) {
		Attachment attach = getFileById(id);
		
		try {
			Map<String, Object>option=new HashMap<>();
			option.put("resource_type", "auto");
			
			cloudinary.uploader().destroy(attach.getCloudinaryId(), option);
			attachmentRepo.delete(attach);
			
			
			} catch (Exception e) {
			throw new RuntimeException("delete failed",e);
			
			
			
		}
	}
	
	private void validateFile(MultipartFile file) {
		if(file.isEmpty()) {
			throw new RuntimeException("File can not be Empty");
			
		}
		long MAX =5*1024*1024;
		if(file.getSize()>MAX) {
			throw new RuntimeException("Max fule size is 5 mb");
			
		}
		List<String>allowed= Arrays.asList("image/png","image/jpg","application/pdf","text/plain","text/doc");
		if(!allowed.contains(file.getContentType())) {
			throw new RuntimeException("invalid file format");
		}
		
	}
	
	
	
}
