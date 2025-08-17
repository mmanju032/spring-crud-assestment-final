package com.demo.bnp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.demo.bnp.entity.Owner;


@Repository
public interface OwnerRepository extends JpaRepository<Owner,Long> {
	
	@Query("SELECT o FROM Owner o WHERE LOWER(o.address.city) = LOWER(:city)")
	List<Owner> findByAddressCity(@Param("city") String city);
	
	@Query("SELECT o FROM Owner o WHERE LOWER(o.gender) = LOWER(:gender) and LOWER(o.address.city) = LOWER(:city)")
	List<Owner> findByGenderAndCity(@Param("gender") String gender, @Param("city") String city);
	
	@Query("SELECT o FROM Owner o JOIN o.pets p WHERE LOWER(p.petType) = LOWER(:type) and LOWER(o.address.city) = LOWER(:city)")
	List<Owner> findByTypeAndCity(@Param("type") String type, @Param("city") String city);
	
	@Query("SELECT o FROM Owner o JOIN o.pets p WHERE p.id.petId = :petId")
	List<Owner> findByPetId(@Param("petId") Long petId);

}
