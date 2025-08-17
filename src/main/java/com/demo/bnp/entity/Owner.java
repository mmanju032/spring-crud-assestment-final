package com.demo.bnp.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "OWNER")
@Data
@NoArgsConstructor
public class Owner implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "OWNER_ID")
	private Long ownerId;

	@Column(name = "OWNER_NAME")
	private String name;

	@Column(name = "FIRST_NAME")
	private String firstName;

	@Column(name = "OWNER_AGE")
	private int age;

	@Column(name = "OWNER_GENDER")
	private String gender;

	@OneToOne(mappedBy = "owner", cascade = { CascadeType.ALL },fetch=FetchType.EAGER)
	private Address address;

	@OneToMany(mappedBy = "owner", cascade = { CascadeType.ALL },fetch=FetchType.EAGER)
	private List<Pet> pets = new ArrayList<>();

}
