package com.sqs.app.service;

import com.sqs.app.constants.AppConstants;

import io.awspring.cloud.sqs.annotation.SqsListener;

public class ListnerService {

	@SqsListener(AppConstants.AWS_SIMPLE_QUEUE)
	public void listenQueueMessages(String message) {

		System.out.println("--------- message: " + message);
	}

}
