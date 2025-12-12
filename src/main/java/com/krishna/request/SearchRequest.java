package com.krishna.request;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.Data;
@Data
public class SearchRequest {
	
	private String planName;
	private String planStatus;
	private String gender;
	@DateTimeFormat(pattern = "yyyy-mm-dd")
	private LocalDate startDate;
	@DateTimeFormat(pattern = "yyyy-mm-dd")
	private LocalDate endDate;

}
