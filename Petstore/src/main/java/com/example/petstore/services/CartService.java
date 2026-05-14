package com.example.petstore.services;

import com.example.petstore.Entity.Cart;
import com.example.petstore.Entity.User;
import com.example.petstore.Entity.petstoreEntity;
import com.example.petstore.Repo.CartRepository;
import com.example.petstore.Repo.Userrepo;
import com.example.petstore.Repo.petstorerepo;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {
	
	@Autowired
	private CartRepository cr;
	
	@Autowired
	private Userrepo ur;
	
	@Autowired
	private petstorerepo pr;


	public List<Cart> getCartByUser(Integer userId) {
		// TODO Auto-generated method stub
		return cr.findByUserId(userId);
	}

	// Update Cart
	public Cart updateCart(Cart cart) {
		// TODO Auto-generated method stub
	    Cart existing = cr.findById(cart.getId())
	            .orElseThrow(() -> new RuntimeException("Cart not found with id: " + cart.getId()));

	    if (cart.getQuantity() != null) {
	        existing.setQuantity(cart.getQuantity());
	    }

	    if (cart.getUser() != null) {
	        existing.setUser(cart.getUser());
	    }

	    if (cart.getPet() != null) {
	        existing.setPet(cart.getPet());
	    }

	    return cr.save(existing);
	}


	public List<Cart> getallitems() {
		// TODO Auto-generated method stub
		
		return cr.findAll();
				
	}

	public Cart addToCart(Integer petid, Integer userid, Integer quantity) {
		// TODO Auto-generated method stub
		User user=ur.findById(userid).orElseThrow(()->new RuntimeException("user not found!"));
		petstoreEntity petstoreentity = pr.findById(petid).orElseThrow(()->new RuntimeException("Pet not found"));
		
		Cart existinCart = cr.findByUserAndPet(user,petstoreentity);
		if(existinCart !=null) {
			existinCart.setQuantity(existinCart.getQuantity()+quantity);
			return cr.save(existinCart);
		}
		Cart newItem = new Cart();
		newItem.setUser(user);
		newItem.setPet(petstoreentity);
		newItem.setQuantity(quantity);
		return cr.save(newItem);
	}
    
	@Transactional
	public void deleteCartItem(Integer userid, Integer petid) {
		// TODO Auto-generated method stub
		User user=ur.findById(userid).orElseThrow(()->new RuntimeException("user not found!"));
		petstoreEntity cart=pr.findById(petid).orElseThrow(()->new RuntimeException("cart not found!"));
		
		cr.deleteByUserIdAndPetId(userid,petid);
		
		
		
	}
	
     @Transactional
	public void deleteAllCartItems(Integer userId) {
		// TODO Auto-generated method stub
		cr.deleteByUserId(userId);
		
	}
	
	
 
}