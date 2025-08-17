package com.demo.bnp.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import com.demo.bnp.entity.Pet;
import com.demo.bnp.model.request.PetsRequest;
import com.demo.bnp.model.response.ApiResponse;
import com.demo.bnp.repository.OwnerRepository;
import com.demo.bnp.repository.PetRepository;

@ExtendWith(MockitoExtension.class)
public class PetServiceTest {

	@InjectMocks
	private PetService petService;

	@Mock
	private OwnerRepository ownerRepo;

	@Mock
	private PetRepository petRepo;

	PetsRequest pet = new PetsRequest();

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);

		pet.setPetAge(2);
		pet.setPetId(2l);
		pet.setPetName("TestPet");
		pet.setPetType("dog");

	}

	@Test
	public void testaddUserSuccess() {

		Pet entity = new Pet();
		entity.setPetAge(0);
//		entity.setPetId(2l);
		entity.setPetName("TestPet");
		entity.setPetType("Dog");

		when(petRepo.save(entity)).thenReturn(entity);
		ApiResponse<Pet> petResponse = petService.addPet(pet);

//		assertEquals(2l, petResponse.getResponse().getPetId());

	}

	@Test
	public void testaddUserFail() {

		Pet entity = new Pet();
		entity.setPetAge(0);
//		entity.setPetId(2l);
		entity.setPetName("TestPet");
		entity.setPetType("Dog");
		when(petRepo.save(entity)).thenThrow(new Exception());

		assertThrows(Exception.class, () -> {
			petService.addPet(pet);
		});

	}

}
