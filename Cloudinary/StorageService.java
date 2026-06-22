package com.TaskmanagementToolB_7.Cloudinary;

import org.springframework.web.multipart.MultipartFile;

public interface StorageService {

	String store(MultipartFile file,String folder);
	byte[] read(String storagePart);
}
