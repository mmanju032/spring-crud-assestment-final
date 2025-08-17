package com.demo.bnp.model.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AddressRequest {
	
	@NotNull
	private Long addressId;	
	@NotEmpty
	private String city;
	@NotEmpty
	private String type;
	private String addressName;
	private String number;

}
