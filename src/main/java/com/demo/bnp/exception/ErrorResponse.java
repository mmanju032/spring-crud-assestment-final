package com.demo.bnp.exception;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ErrorResponse {
	
	private String type;
	private String location;
	private String moreInfo;

}
