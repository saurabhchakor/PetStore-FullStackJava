package com.example.petstore.controller;

import java.security.AllPermission;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.petstore.Entity.Cart;
import com.example.petstore.services.CartService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/cart")
public class CartController{
	
	@Autowired
    private CartService cartService;
    
	
	@GetMapping("/display")
		public List<Cart> getallitems() {
		return cartService.getallitems();
		
		
	}
			
	
    @PostMapping("/add/{id}/{petid}")
    public Cart addToCart(@PathVariable Integer petid,@PathVariable Integer id, @RequestParam(defaultValue = "1") Integer quantity) {
        return cartService.addToCart(petid,id,quantity);
    }

    @GetMapping("/user/{userId}")
    public List<Cart> getCartByUser(@PathVariable Integer userId) {
        return cartService.getCartByUser(userId);
    }

    @PutMapping("/update")
    public Cart updateCart(@RequestBody Cart cart) {
        return cartService.updateCart(cart);
    }

    @DeleteMapping("/delete/{userid}/{petid}")
    public String deleteCartItem(@PathVariable Integer userid, @PathVariable Integer petid ) {
        cartService.deleteCartItem(userid,petid);
        return "Item removed from cart";
    }
	
    
    @DeleteMapping("/deleteAll/{userId}")
    public String deleteAllCartItems(@PathVariable Integer userId) {
        cartService.deleteAllCartItems(userId);
        return "All items removed from cart";
    }
}