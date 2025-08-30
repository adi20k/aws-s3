package com.projects.aditya.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.projects.aditya.service.StorageService;

@RestController
@RequestMapping("/s3")
public class StorageController {
	
	@Autowired
	StorageService s3Service;
	
	
	  @PostMapping(value = "/upload" , consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	    public String upload(@RequestParam("file") MultipartFile file) {
	         s3Service.uploadFile(file.getName(),file);
	         
	         return "File uploaded";
	    }

	    // Download file
	    @GetMapping("/download/{key}")
	    public ResponseEntity<byte[]> download(@PathVariable String key) {
	        byte[] data = s3Service.downloadFile(key);

	        return ResponseEntity.ok()
	                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + key + "\"")
	                .contentType(MediaType.APPLICATION_OCTET_STREAM)
	                .body(data);
	    }

	    // List files
	    @GetMapping("/list")
	    public List<String> listFiles() {
	        return s3Service.listFiles();
	    }

	    // Delete file
	    @DeleteMapping("/delete/{key}")
	    public String delete(@PathVariable String key) {
	        s3Service.deleteFile(key);
	        return "Deleted: " + key;
	    }
	
	
}
