package com.example.petstore.Repo;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.petstore.Entity.Cart;
import com.example.petstore.Entity.User;
import com.example.petstore.Entity.petstoreEntity;

import java.util.List;

public interface CartRepository extends JpaRepository<Cart, Integer> {

    List<Cart> findByUserId(Integer userId);

    List<Cart> findByPetId(Integer petId);

	Cart findByUserAndPet(User user, petstoreEntity petstoreentity);

	
	void deleteByUserIdAndPetId(Integer userid, Integer petid);

	void deleteByUserId(Integer userId);
}