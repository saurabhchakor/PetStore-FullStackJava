package com.example.petstore.controller;

import java.lang.foreign.Linker.Option;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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

import com.example.petstore.Entity.User;
import com.example.petstore.Entity.petstoreEntity;
import com.example.petstore.PetstoreApplication;
import com.example.petstore.Repo.Userrepo;
import com.example.petstore.services.OtpServices;
import com.example.petstore.services.UserServices;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/user")
public class UserController {

    private final PetstoreApplication petstoreApplication;
	
	@Autowired
	private UserServices us;
	
	@Autowired
	private OtpServices otp;


    UserController(PetstoreApplication petstoreApplication) {
        this.petstoreApplication = petstoreApplication;
    }

	

    // Display All Users (READ)
    @GetMapping("/display")
    public List<User> display() {
        return us.display();
    }

    //  Insert User (CREATE)
    @PostMapping("/insert")
    public String dataInsert(@RequestBody List<User> s) {
        us.dataInsert(s);
        return "Data inserted successfully";
    }

    //  Update User (UPDATE)
    @PutMapping("/update/{id}")
    public String updateById(@PathVariable Integer id, @RequestBody User user) {
        us.updateById(id, user);
        return "User updated successfully with id: " + id;
    }

    //  Delete User (DELETE)
    @DeleteMapping("/delete/{id}")
    public String deleteUserById(@PathVariable Integer id) {
        us.deleteUserById(id);
        return "User deleted successfully with id: " + id;
    }

    //  Get User By Id
    @GetMapping("/get/{id}")
    public User getUserById(@PathVariable Integer id) {
        return us.getUserById(id);
    }
    
    // getpetbyuserid
    
    @GetMapping("/{id}/pets")
    public ResponseEntity<List<petstoreEntity>> getpetbyuserid(@PathVariable Integer id)
    {
    	List<petstoreEntity> pets =us.getpetbyuserid(id);
    	if(pets!=null)
    	{
    		return ResponseEntity.ok(pets);
    	}
    	else
    	{
    		return ResponseEntity.notFound().build();
    	}
    }
    
    @PostMapping("/{id}/pets/add")
    public ResponseEntity<String> addPetToUser(@PathVariable Integer id , @RequestBody petstoreEntity p)
    {
    	boolean added = us.addPetToUser(id,p);
    	if(added)
    	{
    		return ResponseEntity.ok("pet registered for user id :" +id);
    	}
    	else
    	{
    		return ResponseEntity.badRequest().body("can not add pet");
    	}
    }
    
    @DeleteMapping("/{id}/pets/deleteby/{petid}")
    public String deletePetFromUser(@PathVariable Integer id, @PathVariable Integer petid)
    {
    return us.deletePetFromUser(id,petid);
    }
    
    
    	@DeleteMapping("/{id}/deleteall")
    	public String deleteAllPet(@PathVariable Integer id)
    	{
    	 return us.deleteAllPet(id);
    	}
    	
//    	@GetMapping("/login")
//    	public ResponseEntity<?> Login (@RequestParam String email , @RequestParam String password)
//    	{
//    		Optional<User> user = us.getUserByEmailPassword(email,password);
//    		
//    		if(user.isPresent())
//    		{
//    			return ResponseEntity.ok(user);
//    		}
//    		else
//    		{
//    			return ResponseEntity.notFound().build();
//    		}
//    		
//    	}
    	
    	@PostMapping("/login")
    	public ResponseEntity<?> login(@RequestParam String email, @RequestParam String password)
    	{
    	    Optional<Optional<User>> user = us.getUserByEmailAndPassword(email,password);

    	    if(user.isPresent())
    	    {
    	        return ResponseEntity.ok(user.get());
    	    }
    	    else
    	    {
    	        return ResponseEntity.notFound().build();
    	    }
    	}
    	
   @PostMapping("/forgot")
   public ResponseEntity<?> Forgot(@RequestBody User newUser)
   {
	   Optional<User> user =us.Forgot(newUser);
	   
	    if(user.isPresent())
	    {
	        return ResponseEntity.ok(user.get());
	    }
	    else
	    {
	        return ResponseEntity.notFound().build();
	    }
   }
	@PostMapping("/adduser")

	public String adduser(@RequestBody User user)

	{

		user.setRole("USER");

		us.adduser(user);

		return "Data inserted successfully :" +user;

	}
	
	@PostMapping("/send-otp")
	public ResponseEntity<?>sendOtp(@RequestBody Map<String , String>body)
	{
		String email = body.get("email");
		
		if(email == null || email.isEmpty()) {
			return ResponseEntity.badRequest().body("Email is required");	
		}
		String response =otp.sendOtp(email);
		return ResponseEntity.ok(response);
	}
	
	@PostMapping("/verify-otp")
	public ResponseEntity<?>verifyOtp(@RequestBody Map<String, String>body)
	{
		String email = body.get("email");
		String otpValue = body.get("otp");
		
		if(email == null || otpValue == null)
		{
			return ResponseEntity.badRequest().body("Email and otp required");
		}
		boolean isValid =otp.verifyOtp(email, otpValue);
		if(isValid) {
			return ResponseEntity.ok("Otp verified successfully");
		}
		else
		{
			return ResponseEntity.status(400).body("Invalid Otp");
		}
	}
	
	@PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody Map<String, String> body){

        String email = body.get("email");
        String newPassword = body.get("newPassword");
        String response = us.resetPassword(email, newPassword);
        if(response.equals("User not found")){
            return ResponseEntity.status(404).body(response);
        }
        return ResponseEntity.ok(response);
    }


    
    
}
                              