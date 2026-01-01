package com.sqs.app.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;

@Configuration
public class SqsConfiguration {

	@Value("${spring.cloud.aws.region.static}")
	private String region;

	@Value("${spring.cloud.aws.credientials.access-key}")
	private String accessKey;

	@Value("${spring.cloud.aws.credientials.secret-key}")
	private String secretKey;

	Logger logger = LoggerFactory.getLogger(getClass());

	@Bean
	public SqsAsyncClient sqsClient() {

		logger.info("============= accessKey: " + accessKey);
		logger.info("============= secretKey: " + secretKey);
		logger.info("============= region: " + region);

		AwsBasicCredentials awsBasicCredentials = AwsBasicCredentials.create(accessKey, secretKey);

		return SqsAsyncClient.builder().region(Region.of(region))
				.credentialsProvider(StaticCredentialsProvider.create(awsBasicCredentials)).build();

	}

}
