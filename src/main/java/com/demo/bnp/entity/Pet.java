package com.demo.bnp.entity;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "PET")
@Data
@NoArgsConstructor
public class Pet implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PetPK id;
	

	private String petName;
	private int petAge;
	private String petType;
	
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="id")
	@JsonIgnore
	private Owner owner;
	

}
