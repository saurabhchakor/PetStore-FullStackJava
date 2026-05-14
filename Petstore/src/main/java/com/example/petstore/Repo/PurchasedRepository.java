package com.example.petstore.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.petstore.Entity.Purchased;
@Repository
public interface PurchasedRepository extends JpaRepository<Purchased, Integer> {

	List<Purchased> findByUserId(Integer userId);
}