package com.example.petstore.Entity;

import java.time.Instant;

import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;

@Entity
@EntityListeners(AuditingEntityListener.class)
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    
    private Integer quantity =1;

    @CreatedDate
    private Instant addedOn;

    @LastModifiedDate
    private Instant updatedOn;

    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"password","role","cart"})
    private User user;

    
    @ManyToOne
    @JoinColumn(name = "pet_id")
    private petstoreEntity pet;
    
    public Cart() {
        super();
    }

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Instant getAddedOn() {
		return addedOn;
	}

	public void setAddedOn(Instant addedOn) {
		this.addedOn = addedOn;
	}

	public Instant getUpdatedOn() {
		return updatedOn;
	}

	public void setUpdatedOn(Instant updatedOn) {
		this.updatedOn = updatedOn;
	}

	public User getUser() {
		return user;  
	}

	public void setUser(User user) {
		this.user = user;
	}

	public petstoreEntity getPet() {
		return pet;
	}

	public void setPet(petstoreEntity pet) {
		this.pet = pet;
	}

	@Override
	public String toString() {
		return "Cart [id=" + id + ", quantity=" + quantity + ", addedOn=" + addedOn + ", updatedOn=" + updatedOn
				+ ", user=" + user + ", pet=" + pet + "]";
	}

	public Cart(Integer id, Integer quantity, Instant addedOn, Instant updatedOn, User user, petstoreEntity pet) {
		super();
		this.id = id;
		this.quantity = quantity;
		this.addedOn = addedOn;
		this.updatedOn = updatedOn;
		this.user = user;
		this.pet = pet;
	}
    
    
}