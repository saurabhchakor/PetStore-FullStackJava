package com.example.petstore.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.petstore.Entity.petstoreEntity;

@Repository
public interface petstorerepo extends JpaRepository<petstoreEntity, Integer> {



	void deletePetsByUserId(Integer id);

}
