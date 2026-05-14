package com.example.petstore.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.petstore.Entity.User;
import com.example.petstore.Entity.petstoreEntity;
import com.example.petstore.services.petstoreservices;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/pets")

public class petstorecontroller {
	
	@Autowired
	private petstoreservices ps;
	
	@GetMapping("/Hello")
	public String display() {
		return "Welcome";
	}
	

   
    @PostMapping("/insert")
    public String insertPet(@RequestBody List<petstoreEntity> pet) {
        ps.addPet(pet);
        return "Pet inserted successfully";
    }
                                                                              
   
    @GetMapping("/display")
    public List<petstoreEntity> displayPets() {
        return ps.getAllPets();
    }
    
    @PutMapping("/update/{id}")
    public String updateById(@PathVariable Integer id, @RequestBody petstoreEntity pet) {
        ps.updateById(id, pet);
        return "Pet updated successfully with id: " + id;
    }

    @DeleteMapping("/delete/{id}")
    public String deletePetById(@PathVariable Integer id) {
        ps.deletePetById(id);
        return "Pet deleted successfully with id: " + id;
    }

    @GetMapping("/get/{id}")
    public petstoreEntity getPetById(@PathVariable Integer id) {
        return ps.getPetById(id);
    }
    
    


}
