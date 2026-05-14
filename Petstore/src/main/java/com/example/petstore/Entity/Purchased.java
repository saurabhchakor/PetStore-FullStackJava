package com.example.petstore.Entity;

import java.time.Instant;

import org.hibernate.annotations.ManyToAny;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
@Entity
public class Purchased {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private Integer quantity;
	private Double price;
	
	private String paymentId;
	private Instant purchaseOn=Instant.now();
	
	private String address;
	private String alternativeContact;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "User_id")
	private User user;
	
	@ManyToOne
	@JoinColumn(name = "pet_id")
	private petstoreEntity pet;
	
	  public Purchased() {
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

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public String getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}

	public Instant getPurchaseOn() {
		return purchaseOn;
	}

	public void setPurchaseOn(Instant purchaseOn) {
		this.purchaseOn = purchaseOn;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getAlternativeContact() {
		return alternativeContact;
	}

	public void setAlternativeContact(String alternativeContact) {
		this.alternativeContact = alternativeContact;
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
		return "Purchased [id=" + id + ", quantity=" + quantity + ", price=" + price + ", paymentId=" + paymentId
				+ ", purchaseOn=" + purchaseOn + ", address=" + address + ", alternativeContact=" + alternativeContact
				+ ", user=" + user + ", pet=" + pet + "]";
	}

	public Purchased(Integer id, Integer quantity, Double price, String paymentId, Instant purchaseOn, String address,
			String alternativeContact, User user, petstoreEntity pet) {
		super();
		this.id = id;
		this.quantity = quantity;
		this.price = price;
		this.paymentId = paymentId;
		this.purchaseOn = purchaseOn;
		this.address = address;
		this.alternativeContact = alternativeContact;
		this.user = user;
		this.pet = pet;
	}
	
	

}
