package com.example.petstore.services;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.petstore.Entity.User;
import com.example.petstore.Entity.petstoreEntity;
import com.example.petstore.Repo.Userrepo;
import com.example.petstore.Repo.petstorerepo;

import jakarta.transaction.Transactional;

@Service
public class UserServices {
	
	@Autowired
	private Userrepo ur;
	
	@Autowired
	private petstorerepo pr;
	
	@Autowired
	private EmailService emailservice;

    // Display All Users
    public List<User> display() {
        return ur.findAll();
    }

    // Insert Single User
    public void dataInsert(List<User> s) {
        ur.saveAll(s);
    }

    // Insert Multiple Users
    public void addAllUsers(List<User> users) {
        ur.saveAll(users);
    }

    // Get User By Id
    public User getUserById(Integer id) {
        return ur.findById(id).orElse(null);
    }

    // Delete User By Id
    public void deleteUserById(Integer id) {
        ur.deleteById(id);
    }

    // Delete All Users
    public void deleteAllUsers() {
        ur.deleteAll();
    }

    // Update User
    public void updateById(Integer id, User user) {

        User existing = ur.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        if (user.getName() != null) {
            existing.setName(user.getName());
        }

        if (user.getEmail() != null) {
            existing.setEmail(user.getEmail());
        }

        if (user.getPassword() != null) {
            existing.setPassword(user.getPassword());
        }

        ur.save(existing);
    }

	public List<petstoreEntity> getpetbyuserid(Integer id) {
		// TODO Auto-generated method stub
		Optional<User> u = ur.findById(id);
		
		return u.map(User :: getPets).orElse(null) ;
	}

	public boolean addPetToUser(Integer id, petstoreEntity p) {
		
		Optional<User> u = ur.findById(id);
		if(u.isPresent())
		{
			User existing =u.get();
			p.setUser(existing);
			pr.save(p);
			return true;
			
		}
		return false;
	}

	public String deletePetFromUser(Integer id, Integer petid) {
		
		User existing =ur.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
		petstoreEntity pet = pr.findById(petid).orElseThrow(()-> new RuntimeException("pet not found"));
		
		if(!pet.getUser().getId().equals(id))
		{
			throw new RuntimeException("this pet does not belong to this user");
		}
		pr.delete(pet);
		return "pet with this id " +petid+ " for this user " +id+ " is deleted!";
		
	}

	@Transactional
	public String deleteAllPet(Integer id) {
		// TODO Auto-generated method stub
		User existing =ur.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
		pr.deletePetsByUserId(id);
		
		
		return "all pets delete userid" +id ;
	}
	


	public Optional<Optional<User>> getUserByEmailAndPassword(String email, String password) {
		// TODO Auto-generated method stub
		Optional<User> existing =ur.findByEmailAndPassword(email,password);
		if(existing == null)
		{
			throw new RuntimeException("Inavalid email and password");
		}
		return Optional.of(existing);
	}
	
	

	public Optional<User> Forgot(User newUser) {
		// TODO Auto-generated method stub
		
		User existing =ur.findByEmail(newUser.getEmail());
		
		if (existing != null)
		{
			existing.setPassword(newUser.getPassword());
			ur.save(existing);
			return Optional.of(existing);
		}
		else
		{
			throw new RuntimeException("User not found");
		}
		
		
	}
	
	public void adduser(User user) {
		ur.save(user);
		String subject = "Welcome to Petstore";
//		String body = "Hello" +user.getName()+",\n\n"+
//		"Welcome to Petstore!🐶🐶 \n"+
//				"Your registration was successfull , we are excited to have u with us!! \n"+
//		"Warm-regards ,\n"+
//				"Petstore.comteam";
		
		String body = "<div style='font-family:Arial;padding:20px;background:#f4f4f4;'>"
		        + "<div style='max-width:600px;margin:auto;background:white;padding:20px;border-radius:10px;'>"
		        + "<h2 style='color:#3b82f6;'>Welcome to PetStore 🐶</h2>"
		        + "<p>Hello <b>" + user.getName() + "</b>,</p>"
		        + "<p>Your registration was successful 🎉</p>"
		        + "<p>We are excited to have you with us!</p>"
		        + "<hr/>"
		        + "<p style='font-size:12px;color:gray;'>PetStore Team</p>"
		        + "</div></div>";
		
		System.out.println("email is sent to the user"+user.getEmail());
		emailservice.sendEmail(user.getEmail(), subject, body);
	}

	public String resetPassword(String email, String newPassword) {
		// TODO Auto-generated method stub
		User user = ur.findByEmail(email);

		if(user == null){
		    return "User not found";
		}

		user.setPassword(newPassword);
		ur.save(user);

		
		String subject = "Welcome to Petstore";
//		String body = "Hello" +user.getName()+",\n\n"+
//		"Welcome to Petstore!🐶🐶 \n"+
//				"Your Password reset successfull , login !! \n"+
//		"Warm-regards ,\n"+
//				"Petstore.comteam";
		
		String body = "<div style='font-family:Segoe UI,Arial,sans-serif;background:#f4f6f9;padding:30px;'>"
			    + "<div style='max-width:600px;margin:auto;background:white;border-radius:12px;overflow:hidden;box-shadow:0 4px 15px rgba(0,0,0,0.1);'>"

			    // Header
			    + "<div style='background:linear-gradient(90deg,#22c55e,#16a34a);padding:20px;text-align:center;color:white;'>"
			    + "<h1 style='margin:0;'>PetStore 🐶</h1>"
			    + "<p style='margin:5px 0 0;'>Password Updated Successfully</p>"
			    + "</div>"

			    // Body
			    + "<div style='padding:25px;'>"
			    + "<p style='font-size:16px;'>Hello <b>" + user.getName() + "</b>,</p>"
			    + "<p>Your password has been <b style='color:#22c55e;'>successfully reset</b>.</p>"
			    + "<p>You can now login using your new password.</p>"

			    // Info box
			    + "<div style='background:#f1f5f9;padding:15px;border-radius:8px;margin:20px 0;'>"
			    + "<p style='margin:0;'>🔒 If you did not request this change, please contact support immediately.</p>"
			    + "</div>"

			    // Button
			    + "<div style='text-align:center;margin-top:20px;'>"
			    + "<a href='http://localhost:5173/login' style='padding:12px 25px;background:#3b82f6;color:white;text-decoration:none;border-radius:6px;font-weight:bold;'>Login Now</a>"
			    + "</div>"

			    + "</div>"

			    // Footer
			    + "<div style='background:#f9fafb;padding:15px;text-align:center;font-size:12px;color:gray;'>"
			    + "© 2026 PetStore. All rights reserved."
			    + "</div>"

			    + "</div></div>";
		
		System.out.println("email is sent to the user"+user.getEmail());
		emailservice.sendEmail(user.getEmail(), subject, body);
		return "Password reset successful";
		
	}
	
	

	
}
