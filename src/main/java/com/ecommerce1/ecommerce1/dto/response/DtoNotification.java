package com.ecommerce1.ecommerce1.dto.response;

import java.time.LocalDate;

import lombok.Builder;
@Builder
public record DtoNotification(
		String userId,
		String message,
		boolean Status,
		LocalDate datePsted) {

}
