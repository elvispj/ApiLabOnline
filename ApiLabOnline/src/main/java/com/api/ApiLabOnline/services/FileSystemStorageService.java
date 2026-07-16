package com.api.ApiLabOnline.services;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import javax.annotation.PostConstruct;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileSystemStorageService implements StorageServices {

	private Logger log = LogManager.getLogger(this.getClass());

	@Value("${media.location}")
	private String mediaLocation;
	
	private Path rootLocation;

	@Override
	@PostConstruct
	public void init() throws IOException  {
		System.out.println("Inicia");
		System.out.println("mediaLocation == "+mediaLocation);
		rootLocation = Paths.get(mediaLocation);
		Files.createDirectories(rootLocation);
	}

	@Override
	public String storage(MultipartFile file) {
		try {
			if(file.isEmpty()) {
				throw new RuntimeException("Faile to storage empity file");
			}
			String filename=file.getOriginalFilename();
			Path destinationFile = rootLocation.resolve(Paths.get(filename)).normalize().toAbsolutePath();
			try(InputStream inputStream = file.getInputStream()){
				Files.copy(inputStream, destinationFile, StandardCopyOption.REPLACE_EXISTING);
			} 
	
			return filename;
		}catch (IOException e) {
			log.error("Error al almacenar el archivo", e);
			throw new RuntimeException("Faile to store file",e);
		}
	}

	@Override
	public Resource loadAsResource(String filename) {
		try {
			Path file = rootLocation.resolve(filename);
			Resource resource = new UrlResource((file.toUri()));
			if(resource.exists() || resource.isReadable()){
				return resource;
			}else {
				throw new RuntimeException("Could not read file; "+filename);
			}
			
		}catch(MalformedURLException e) {
			log.error("Error al leer el archivo", e);
			throw new RuntimeException("Could not read file",e);
		}
	}

}
