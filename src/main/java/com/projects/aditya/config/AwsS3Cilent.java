package com.projects.aditya.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
@Configuration
public class AwsS3Cilent {

	private static Environment env;

	public AwsS3Cilent(Environment env) {
		this.env = env;
	}
	
	
	@Bean
	public S3Client S3Client() {  AwsBasicCredentials creds = AwsBasicCredentials.create(
            env.getProperty("aws.accessKey"),
            env.getProperty("aws.secretKey")
    );

    return S3Client.builder()
            .region(Region.of(env.getProperty("aws.region", "ap-south-1"))) // default Mumbai
            .credentialsProvider(StaticCredentialsProvider.create(creds))
            .build();}

}
