package com.demo.bnp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
public class PetPK {
	
	@Column(name = "OWNER_ID")
	private Long ownerId;
	@Column(name = "PET_ID")
	private Long petId;

}
