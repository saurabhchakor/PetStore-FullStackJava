package com.example.petstore.controller;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import com.example.petstore.Entity.OrderTransactionDetailsEntity;
import com.example.petstore.Entity.Purchased;
import com.example.petstore.Entity.User;
import com.example.petstore.Entity.petstoreEntity;
import com.example.petstore.Repo.PurchasedRepository;
import com.example.petstore.Repo.Userrepo;
import com.example.petstore.Repo.petstorerepo;
import com.example.petstore.services.OrderServices;
import com.example.petstore.services.PaymentService;

@RestController
@CrossOrigin(origins = "*")
public class PaymentTransactionController {
	
	
	  @Autowired
	    private PaymentService paymentService;
	  
	  @Autowired
	  private PurchasedRepository purchasedRepository;

    @Autowired
    private OrderServices orderservices;
    
    @Autowired
    private Userrepo userRepository;
    
    @Autowired
    private petstorerepo petRepository;

    @CrossOrigin(origins = "*")
    @GetMapping("/getTransaction/{amount}")
    public OrderTransactionDetailsEntity getTransaction(@PathVariable(name="amount") double amount) {
        OrderTransactionDetailsEntity transactionDetails = orderservices.orderCreateTransaction(amount);
        if (transactionDetails != null) {
            return transactionDetails;
        } else {
            return null;
        }
    }
    
   
    
//    @PostMapping("/verify")
//    public ResponseEntity<?> savePurchased(@RequestBody List<Purchased> items) {
//        purchasedRepository.saveAll(items);
//        return ResponseEntity.ok("Saved");
//    }
    
    @PostMapping("/verify")
    public ResponseEntity<?> savePurchased(@RequestBody List<Map<String, Object>> items) {

        List<Purchased> list = new ArrayList();

        for (Map<String, Object> item : items) {

            Purchased p = new Purchased();

            p.setQuantity((Integer) item.get("quantity"));
            p.setPrice(Double.valueOf(item.get("price").toString()));
            p.setPaymentId((String) item.get("paymentId"));
            p.setAddress((String) item.get("address"));
            p.setAlternativeContact((String) item.get("alternativeContact"));

           
            Map<String, Object> userMap = (Map<String, Object>) item.get("user");
            Map<String, Object> petMap = (Map<String, Object>) item.get("pet");

            Integer userId = (Integer) userMap.get("id");
            Integer petId = (Integer) petMap.get("id");

            User user = userRepository.findById(userId).orElseThrow();
            petstoreEntity pet = petRepository.findById(petId).orElseThrow();

            p.setUser(user);
            p.setPet(pet);

            list.add(p);
        }

        purchasedRepository.saveAll(list);

        return ResponseEntity.ok("Saved ✅");
    }
    
    
//    getallpurcheditems
    
    @GetMapping("/purchased/user/{userId}")
    public ResponseEntity<?> getUserPurchases(@PathVariable Integer userId) {

        List<Purchased> list = purchasedRepository.findByUserId(userId);

        return ResponseEntity.ok(list);
    }
  
  

    
}