package com.demo.bnp.service;

import static org.hamcrest.CoreMatchers.any;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.util.Assert;

import com.demo.bnp.entity.Owner;
import com.demo.bnp.model.request.AddUserRequest;
import com.demo.bnp.model.request.AddressRequest;
import com.demo.bnp.model.request.PetsRequest;
import com.demo.bnp.model.response.ApiResponse;
import com.demo.bnp.repository.OwnerRepository;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

	@InjectMocks
	private UserService userService;

	@Mock
	private OwnerRepository ownerRepo;
	
	AddUserRequest userRequest;
	AddressRequest addressRequest;
	List<PetsRequest> pets = new ArrayList<>();	

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
		
		userRequest = new AddUserRequest();
		
		addressRequest = new AddressRequest();
		
		addressRequest.setAddressId(1l);
		addressRequest.setAddressName("TestAddr");
		addressRequest.setCity("testCity");
		addressRequest.setNumber("100");
		addressRequest.setType("Home");
		
		
		PetsRequest pet = new PetsRequest();
		pet.setPetAge(2);
		pet.setPetId(2l);
		pet.setPetName("TestPet");
		pet.setPetType("dog");
		pets.add(pet);
			
		
		userRequest.setAge(30);
		userRequest.setFirstName("TestFirstName");
		userRequest.setGender("Male");
		userRequest.setName("TestName");	
		userRequest.setAddressReq(addressRequest);
		userRequest.setPets(pets);
		

	}

	@Test
	public void testaddUserSuccess() {
		
		Owner entity = new Owner();	
		entity.setOwnerId(1l);
		entity.setAge(30);
		entity.setName("TestName");
		entity.setFirstName("TestFirstName");

		when(ownerRepo.save(entity)).thenReturn(entity);
		
		ApiResponse<Owner> user = userService.addUser(userRequest);
		
		assertEquals("TestName",user.getResponse().getName());
		assertEquals(1l,user.getResponse().getOwnerId());
	

	}
	
	@Test
	public void testaddUserFail() {
		
		Owner entity = new Owner();	
		entity.setOwnerId(1l);
		entity.setAge(30);
		entity.setName("TestName");
		entity.setFirstName("TestFirstName");
		when(ownerRepo.save(entity)).thenThrow(new Exception());
			
		assertThrows(Exception.class , () -> {userService.addUser(userRequest);});
	
	}

}
