package com.demo.bnp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.bnp.entity.Pet;
import com.demo.bnp.model.request.PetsRequest;
import com.demo.bnp.model.response.ApiResponse;
import com.demo.bnp.service.PetService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pets")
public class PetController {
	
	@Autowired
	private PetService petService;

	@PostMapping(value = "/addPet", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ApiResponse<Pet>> addPet(@Valid @RequestBody PetsRequest pet) {

		ApiResponse<Pet> response = petService.addPet(pet);
		return new ResponseEntity<>(response, HttpStatus.CREATED);

	}
	@DeleteMapping(value = "/deletePet/{ownerId}/{petId}")
	public ResponseEntity<String> deleteUser(@PathVariable Long ownerId,@PathVariable Long petId) {
		
		petService.deletePet(ownerId,petId);
		return new ResponseEntity<>("Pet Deleted", HttpStatus.OK);
	}

	@GetMapping(value = "/getAllPets")
	public ResponseEntity<ApiResponse<List<Pet>>> getAllPets() {
		
		ApiResponse<List<Pet>> response = petService.getAllPets();
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

}
