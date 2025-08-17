package com.demo.bnp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
public class AddressPK {
	
	@Column(name = "OWNER_ID")
	private Long ownerId;
	@Column(name = "ADDRESS_ID")
	private Long AddressId;

}
