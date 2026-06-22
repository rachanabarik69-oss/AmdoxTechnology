package com.TaskmanagementToolB_7.Cloudinary;

import java.nio.file.*;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.env.Environment;





@Service
public class StorageServiceImpl implements StorageService {

//	@Autowired
//	private StorageService storageService;
	
//	@Autowired
	private Path baseDirs;
	
	public StorageServiceImpl(Environment env) {
		String dir=env.getProperty("attachments.storage.local.base_dir","/tmp/attachments");
		this.baseDirs=Paths.get(dir).toAbsolutePath();
		
		try {
			Files.createDirectories(baseDirs);
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
		}
	@Override
	public String store(MultipartFile file,String folder) {
		String fileName=StringUtils.cleanPath(file.getOriginalFilename());
		String ext="";
		
		int i =fileName.lastIndexOf(".");
		
		if (i>=0)ext=fileName.substring(i);
		String key=folder+"/"+UUID. randomUUID()+ext;
		Path target= baseDirs.resolve(key);
		
		try {
//			Files.createDirectories(target, null);
			
			Files.createDirectories(target.getParent());
			
			Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
			return target. toString();
			
		} catch (Exception e) {
			throw new RuntimeException("Failed to store the file",e);
		}
	}
	
	@Override
	public byte[]read (String storagePath){
			try {
			return Files.readAllBytes(Paths.get(storagePath));
			} catch (Exception e) {
			throw new RuntimeException(e);
}
	}
}
