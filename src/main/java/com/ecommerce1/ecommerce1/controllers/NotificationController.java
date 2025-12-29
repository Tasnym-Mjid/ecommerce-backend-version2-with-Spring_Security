package com.ecommerce1.ecommerce1.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce1.ecommerce1.dto.request.NotificationDto;
import com.ecommerce1.ecommerce1.dto.response.DtoNotification;
import com.ecommerce1.ecommerce1.service.NotificationService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/notification")
@CrossOrigin
@Slf4j
@RequiredArgsConstructor
public class NotificationController {
	
	private final NotificationService notificationService;
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public String addNotification(@RequestBody NotificationDto notificationDto) {
		
		return notificationService.addNotification(notificationDto);
		
	}
	
	@GetMapping
    public List<DtoNotification> getNotification(@RequestParam("userId") String userId) {
		
		return notificationService.getNotificationByIdOrGeneral(userId);
		
	}

}
