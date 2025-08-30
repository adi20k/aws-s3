package com.projects.aditya.service;

import java.io.IOException;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import software.amazon.awssdk.core.ResponseInputStream;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Request;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Object;

@Service
public class StorageService {
	@Autowired
	private S3Client s3Client;
	private final String bucketName = "aws-s3-demo-aditya";

	public void uploadFile(String keyName, MultipartFile file) {
		String key = UUID.randomUUID() + "_" + file.getOriginalFilename();

		try {
			PutObjectRequest request = PutObjectRequest.builder().bucket(bucketName).key(key)
					.contentType(file.getContentType()).build();

			s3Client.putObject(request, RequestBody.fromBytes(file.getBytes()));
		} catch (IOException e) {
			throw new RuntimeException("Upload failed", e);
		}
	}

	public byte[] downloadFile(String key) {
		GetObjectRequest request = GetObjectRequest.builder().bucket(bucketName).key(key).build();

		try (ResponseInputStream<GetObjectResponse> s3Object = s3Client.getObject(request)) {
			return s3Object.readAllBytes();
		} catch (IOException e) {
			throw new RuntimeException("Download failed", e);
		}
	}

	public List<String> listFiles() {
		ListObjectsV2Request request = ListObjectsV2Request.builder().bucket(bucketName).build();

		return s3Client.listObjectsV2(request).contents().stream().map(S3Object::key).collect(Collectors.toList());
	}

	public void deleteFile(String key) {
		DeleteObjectRequest request = DeleteObjectRequest.builder().bucket(bucketName).key(key).build();
		s3Client.deleteObject(request);

	}

}
