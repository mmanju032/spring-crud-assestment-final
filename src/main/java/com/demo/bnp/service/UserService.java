package com.demo.bnp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import com.demo.bnp.entity.Address;
import com.demo.bnp.entity.AddressPK;
import com.demo.bnp.entity.Owner;
import com.demo.bnp.entity.Pet;
import com.demo.bnp.entity.PetPK;
import com.demo.bnp.exception.InternalServiceException;
import com.demo.bnp.exception.RecordNotFoundException;
import com.demo.bnp.model.request.AddUserRequest;
import com.demo.bnp.model.request.AddressRequest;
import com.demo.bnp.model.request.PetsRequest;
import com.demo.bnp.model.response.ApiResponse;
import com.demo.bnp.repository.OwnerRepository;

@Service
public class UserService {

	private static final Logger LOGGER = LoggerFactory.getLogger(UserService.class);

	private OwnerRepository ownerRepo;

	public UserService(OwnerRepository ownerRepo) {
		this.ownerRepo = ownerRepo;
	}

	@Transactional
	public ApiResponse<Owner> addUser(AddUserRequest userRequest) {
		ApiResponse<Owner> response = new ApiResponse<>();

		try {
			Owner mapUserRequest = mapUserRequest(userRequest);
			response.setResponse(ownerRepo.save(mapUserRequest));
		} catch (Exception ex) {
			LOGGER.error("exception while adding user ::: {} ", ex);
			throw InternalServiceException.builder().type("Add user error").location("addUser")
					.moreInfo(ex.getMessage()).build();
		}
		return response;

	}

	private Owner mapUserRequest(AddUserRequest userRequest) {
		Owner userEntity = new Owner();
		List<PetsRequest> petsList = userRequest.getPets();

		userEntity.setOwnerId(userRequest.getOwnerId());
		userEntity.setAge(userRequest.getAge());
		userEntity.setFirstName(userRequest.getFirstName());
		userEntity.setName(userRequest.getName());
		userEntity.setGender(userRequest.getGender());

		if (userRequest.getAddressReq() != null) {
			populateAddressEntity(userRequest.getAddressReq(), userEntity);
		}

		if (!CollectionUtils.isEmpty(petsList)) {
			populatePetsEntity(petsList, userEntity);
		}
		return userEntity;

	}

	private void populateAddressEntity(AddressRequest addressRequest, Owner userEntity) {

		Address addressEntity = new Address();
		AddressPK addressPK = new AddressPK();	
		addressPK.setAddressId(addressRequest.getAddressId());
		addressPK.setOwnerId(userEntity.getOwnerId());
		addressEntity.setId(addressPK);
		addressEntity.setAddressName(addressRequest.getAddressName());
		addressEntity.setCity(addressRequest.getCity());
		addressEntity.setNumber(addressRequest.getNumber());
		addressEntity.setType(addressRequest.getType());
		addressEntity.setOwner(userEntity);
		userEntity.setAddress(addressEntity);

	}

	private void populatePetsEntity(List<PetsRequest> petsList, Owner userEntity) {

		List<Pet> petEntities = new ArrayList<>();		
		petsList.parallelStream().forEach(petReq -> {
			Pet petEntity = new Pet();
			PetPK petPK = new PetPK();
			petPK.setPetId(petReq.getPetId());
			petPK.setOwnerId(userEntity.getOwnerId());
			petEntity.setId(petPK);
			petEntity.setPetAge(petReq.getPetAge());
			petEntity.setPetName(petReq.getPetName());
			petEntity.setPetType(petReq.getPetType());
			petEntity.setOwner(userEntity);
			petEntities.add(petEntity);
		});

		userEntity.setPets(petEntities);

	}

	public ApiResponse<List<Owner>> getAllUsers() {
		ApiResponse<List<Owner>> response = new ApiResponse<>();
		try {
			response.setResponse(ownerRepo.findAll());
		} catch (Exception ex) {
			LOGGER.error("exception while getAllUsers ::: {} ", ex);
			throw InternalServiceException.builder().type("Fetch users error").location("getAllUsers")
					.moreInfo(ex.getMessage()).build();
		}
		return response;
	}

	public ApiResponse<Owner> getAllPetsByUserId(Long userId) {
		ApiResponse<Owner> response = new ApiResponse<>();
		try {
			response.setResponse(ownerRepo.findById(userId).get());
		} catch (Exception ex) {
			LOGGER.error("exception while getAllPetsByUserId ::: {} ", ex);
			throw InternalServiceException.builder().type("Fetch userById error").location("getAllPetsByUserId")
					.moreInfo(ex.getMessage()).build();
		}
		return response;
	}

	public ApiResponse<List<Owner>> getAllPetsByCity(String city) {
		ApiResponse<List<Owner>> response = new ApiResponse<>();
		try {
			response.setResponse(ownerRepo.findByAddressCity(city));
		} catch (Exception ex) {
			LOGGER.error("exception while getAllPetsByCity ::: {} ", ex);
			throw InternalServiceException.builder().type("Fetch userByCity error").location("getAllPetsByCity")
					.moreInfo(ex.getMessage()).build();
		}
		return response;
	}

	public ApiResponse<List<Owner>> getAllPetsByGenderAndCity(String gender, String city) {
		ApiResponse<List<Owner>> response = new ApiResponse<>();
		try {
			response.setResponse(ownerRepo.findByGenderAndCity(gender, city));
		} catch (Exception ex) {
			LOGGER.error("exception while getAllPetsByGenderAndCity ::: {} ", ex);
			throw InternalServiceException.builder().type("Fetch userByGenderAndCity error")
					.location("getAllPetsByGenderAndCity").moreInfo(ex.getMessage()).build();
		}
		return response;
	}

	public ApiResponse<List<Owner>> getAllPetsByTypeAndCity(String type, String city) {
		ApiResponse<List<Owner>> response = new ApiResponse<>();
		try {
			response.setResponse(ownerRepo.findByTypeAndCity(type, city));
		} catch (Exception ex) {
			LOGGER.error("exception while getAllPetsByTypeAndCity ::: {} ", ex);
			throw InternalServiceException.builder().type("Fetch userByTypeAndCity error")
					.location("getAllPetsByTypeAndCity").moreInfo(ex.getMessage()).build();
		}
		return response;
	}

	@Transactional
	public void deleteUser(Long userId) {
		try {
			Optional<Owner> ownerToDelete = ownerRepo.findById(userId);
			if (ownerToDelete.isPresent()) {
				ownerRepo.deleteById(userId);
			} else {
				throw RecordNotFoundException.builder().type("userId not found").location("deleteUser")
						.moreInfo("userId not found").build();
			}

		} catch (RecordNotFoundException ex) {
			throw ex;
		} catch (Exception ex) {
			LOGGER.error("exception while deleteUser ::: {} ", ex);
			throw InternalServiceException.builder().type("delete user error").location("deleteUser")
					.moreInfo(ex.getMessage()).build();
		}

	}

}
