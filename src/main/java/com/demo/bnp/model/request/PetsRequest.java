package com.demo.bnp.model.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PetsRequest {
	
	@NotNull
	private Long petId;	
	@NotEmpty
	private String petName;
	private int petAge;
	@NotEmpty
	private String petType;

}
