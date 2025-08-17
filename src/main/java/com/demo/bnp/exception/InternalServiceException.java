package com.demo.bnp.exception;

import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class InternalServiceException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	
	private String type;
	private String location;
	private String moreInfo;

}
