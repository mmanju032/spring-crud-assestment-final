package com.demo.bnp.entity;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ADDRESS")
@Data
@NoArgsConstructor
public class Address implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private AddressPK id;

	private String city;
	private String type;
	private String addressName;
	private String number;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="id")
	@JsonIgnore
	private Owner owner;

}
