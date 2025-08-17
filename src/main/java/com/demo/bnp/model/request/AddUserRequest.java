package com.demo.bnp.model.request;

import java.util.ArrayList;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AddUserRequest {
	
	private Long ownerId;
	@NotEmpty
	private String name;
	@NotEmpty
	private String firstName;
	private int age;
	@NotEmpty
	private String gender;
	@Valid
	private AddressRequest addressReq;
	@Valid
	private List<PetsRequest> pets = new ArrayList<>();

}
