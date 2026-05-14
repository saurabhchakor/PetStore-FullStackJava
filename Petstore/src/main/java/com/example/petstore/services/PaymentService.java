package com.example.petstore.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.petstore.Entity.Purchased;
import com.example.petstore.Entity.User;
import com.example.petstore.Entity.petstoreEntity;
import com.example.petstore.Repo.PurchasedRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Service
public class PaymentService {
    
    @Autowired
    private PurchasedRepository purchasedRepository;

    
    
    
    
    
    
}