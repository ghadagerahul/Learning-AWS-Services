package com.sqs.app.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sqs.app.service.ProducerService;

@RestController
@RequestMapping("/sqs")
public class SqsController {

	Logger logger = LoggerFactory.getLogger(getClass());

	@Autowired
	private ProducerService producerService;

	@GetMapping("/sendMessage/{message}")
	public ResponseEntity<String> sendMessage(@PathVariable String message) {

		logger.info("========== Message is: " + message);

		producerService.produceMessage(message);

		return ResponseEntity.ok("Message Sent SunncessFully");

	}

}
