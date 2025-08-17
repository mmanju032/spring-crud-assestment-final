package com.demo.bnp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.demo.bnp.entity.Pet;
import com.demo.bnp.entity.PetPK;

@Repository
public interface PetRepository extends JpaRepository<Pet,PetPK> {

	@Query("SELECT p FROM Pet p WHERE p.id.petId = :petId and p.id.ownerId = :ownerId")
	Optional<Pet> findByEmbdedId(@Param("ownerId") Long ownerId,@Param("petId") Long petId);

}
