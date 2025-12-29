package com.ecommerce1.ecommerce1.service;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ecommerce1.ecommerce1.dto.request.NotificationDto;
import com.ecommerce1.ecommerce1.dto.response.DtoNotification;
import com.ecommerce1.ecommerce1.entities.Notification;
import com.ecommerce1.ecommerce1.repository.NotificationRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class NotificationService {

	private final NotificationRepository notificationRepository;

	@Transactional
	public String addNotification(NotificationDto notificationDto) {
		if (notificationDto!=null && notificationDto.message()!=null) {
			Notification notification= Notification.builder().createdAt(LocalDate.now())
					                                         .message(notificationDto.message())
					                                         .userId(notificationDto.userId())
					                                         .status(notificationDto.Status())
					                                         .build();
			notificationRepository.save(notification);
			return "Notification added successfully";
		}else {
			
			return "Fields are null";
		}
		
	}
	
	public List<DtoNotification> getNotificationByIdOrGeneral(String id) {
		
		return notificationRepository.findByIdAndByAll(id).orElse(Collections.emptyList())
				.stream()
				.map(n -> DtoNotification.builder()
						.userId(n.getUserId())
						.datePsted(n.getCreatedAt())
						.message(n.getMessage())
						.Status(n.isStatus())
						.build()).collect(Collectors.toList());
				
	}
}
