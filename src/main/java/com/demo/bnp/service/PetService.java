package com.demo.bnp.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demo.bnp.entity.Owner;
import com.demo.bnp.entity.Pet;
import com.demo.bnp.entity.PetPK;
import com.demo.bnp.exception.InternalServiceException;
import com.demo.bnp.exception.RecordNotFoundException;
import com.demo.bnp.model.request.PetsRequest;
import com.demo.bnp.model.response.ApiResponse;
import com.demo.bnp.repository.OwnerRepository;
import com.demo.bnp.repository.PetRepository;

@Service
public class PetService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PetService.class);

	private PetRepository petRepo;

	private OwnerRepository ownerRepo;

	public PetService(PetRepository petRepo, OwnerRepository ownerRepo) {
		this.petRepo = petRepo;
		this.ownerRepo = ownerRepo;
	}

	public ApiResponse<Pet> addPet(PetsRequest petRequest) {
		ApiResponse<Pet> response = new ApiResponse<>();
		try {
			Pet pet = mapPetRequest(petRequest);
			response.setResponse(petRepo.save(pet));
		} catch (Exception ex) {
			LOGGER.error("exception while adding pet ::: {} ", ex);
			throw InternalServiceException.builder().type("Add pet error").location("addPet").moreInfo(ex.getMessage())
					.build();
		}
		return response;

	}

	private Pet mapPetRequest(PetsRequest petRequest) {
		Pet petEntity = new Pet();
		PetPK petPK = new PetPK();
		petPK.setPetId(petRequest.getPetId());
		petPK.setOwnerId(null);
		petEntity.setId(petPK);
		petEntity.setPetName(petRequest.getPetName());
		petEntity.setPetType(petRequest.getPetType());
		petEntity.setPetAge(petRequest.getPetAge());
		return petEntity;
	}

	public ApiResponse<List<Pet>> getAllPets() {
		ApiResponse<List<Pet>> response = new ApiResponse<>();
		try {
			response.setResponse(petRepo.findAll());
		} catch (Exception ex) {
			LOGGER.error("exception while getAllPets ::: {} ", ex);
			throw InternalServiceException.builder().type("Fetch pets error").location("getAllPets")
					.moreInfo(ex.getMessage()).build();
		}
		return response;
	}

	@Transactional
	public void deletePet(Long ownerId,Long petId) {
		try {
			Optional<Pet> petToDelete = petRepo.findByEmbdedId(ownerId,petId);
			if (petToDelete.isPresent()) {
				ownerRepo.findByPetId(petId).parallelStream().forEach(parent -> deleteChild(parent, petToDelete.get()));
			} else {
				throw RecordNotFoundException.builder().type("petId not found").location("deletePet")
						.moreInfo("petId not found").build();
			}

		} catch (RecordNotFoundException ex) {
			throw ex;
		} catch (Exception ex) {
			LOGGER.error("exception while deletePet ::: {} ", ex);
			throw InternalServiceException.builder().type("delete pet error").location("deletePet")
					.moreInfo(ex.getMessage()).build();
		}

	}

	private void deleteChild(Owner parent, Pet pet) {
		parent.getPets().remove(pet);
		ownerRepo.save(parent);
		petRepo.delete(pet);
	}

}
