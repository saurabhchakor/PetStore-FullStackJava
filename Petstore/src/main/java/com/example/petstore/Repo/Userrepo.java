package com.example.petstore.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.petstore.Entity.User;

@Repository

public interface Userrepo extends JpaRepository<User, Integer>{

	Optional<User> findByEmailAndPassword(String email, String password);

	  User findByEmail(String email) ;
	
	
	  
	  

}
