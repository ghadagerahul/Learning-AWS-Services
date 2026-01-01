package com.sqs.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.sqs.app.constants.AppConstants;

import io.awspring.cloud.sqs.operations.SqsTemplate;

@Service
public class ProducerService {

	@Autowired
	private SqsTemplate sqsTemplate;

//	@Value("${aws.queue.name}")
//	private String queueName;

	public void produceMessage(String message) {

		sqsTemplate.send(AppConstants.AWS_SIMPLE_QUEUE, message);

	}

}
