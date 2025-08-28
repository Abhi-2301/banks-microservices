package com.eazybytes.accounts.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Schema(
		name="Error Response",
		description = "schema to hold error information"
		)

public class ErrorResponseDto {

	@Schema(
			description = "API Path invoked by client"
			)
    private String apiPath;
		
	@Schema(
			description = "error code representing the error happened"
			)
    private HttpStatus errorCode;

	@Schema(
			description = "error message representing the error happened"
			)
    private String errorMessage;
	
	@Schema(
			 description = "time representing the error happened"
			)
	
    private LocalDateTime errorTime;
}
