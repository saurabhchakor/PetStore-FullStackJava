package com.example.petstore.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.petstore.Entity.petstoreEntity;
import com.example.petstore.Repo.petstorerepo;

@Service
public class petstoreservices {
	
	@Autowired
	private petstorerepo pr;

	public void addPet(List<petstoreEntity> pets) {

	    for (petstoreEntity pet : pets) {

	        // 🔥 VERY IMPORTANT FIX
	        if (pet.getStatus() == null) {
	            pet.setStatus(true);
	        }

	        pr.save(pet);   // save one by one
	    }
	}
		
	

	public List<petstoreEntity> getAllPets() {
		// TODO Auto-generated method stub
		
		return pr.findAll();
	}
	
	public void addAllPets(List<petstoreEntity> pets) {
	    pr.saveAll(pets);
	}

	public petstoreEntity getPetById(Integer id) {
	    return pr.findById(id).orElse(null);
	}

	public void deletePetById(Integer id) {
	    pr.deleteById(id);
	}

	public void deleteAllPets() {
	    pr.deleteAll();
	}

	public void updateById(Integer id, petstoreEntity pet) {

	    petstoreEntity existing = pr.findById(id)
	            .orElseThrow(() -> new RuntimeException("Pet not found with id: " + id));

	    if (pet.getName() != null) {
	        existing.setName(pet.getName());
	    }

	    if (pet.getBreed() != null) {
	        existing.setBreed(pet.getBreed());
	    }

	    if (pet.getAge() != null) {
	        existing.setAge(pet.getAge());
	    }

	    if (pet.getGender() != null) {
	        existing.setGender(pet.getGender());
	    }

	    existing.setStatus(pet.getStatus());

	    if (pet.getPrice() != 0) {
	        existing.setPrice(pet.getPrice());
	    }

	    if (pet.getImgurl() != null) {
	        existing.setImgurl(pet.getImgurl());
	    }

	    pr.save(existing);
	}
	
	

}
