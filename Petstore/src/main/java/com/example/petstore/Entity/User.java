package com.example.petstore.Entity;

import java.time.Instant;
import java.util.List;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
@EntityListeners(AuditingEntityListener.class)

public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	private String name;

	@Column(unique = true)
	private String email;

	private String password;
	private String role;

	@CreatedDate
	private Instant createdate;

	@LastModifiedDate
	@Column(name = "lastmodifydate")
	private Instant lastmodifydate;

	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<petstoreEntity> pets;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public Instant getCreatedate() {
		return createdate;
	}

	public void setCreatedate(Instant createdate) {
		this.createdate = createdate;
	}

	public Instant getLastmodifydate() {
		return lastmodifydate;
	}

	public void setLastmodifydate(Instant lastmodifydate) {
		this.lastmodifydate = lastmodifydate;
	}

	public List<petstoreEntity> getPets() {
		return pets;
	}

	public void setPets(List<petstoreEntity> pets) {
		this.pets = pets;
	}

	@Override
	public String toString() {
		return "User [id=" + id + ", name=" + name + ", email=" + email + ", password=" + password + ", role=" + role
				+ ", createdate=" + createdate + ", lastmodifydate=" + lastmodifydate + ", pets=" + pets + "]";
	}

	public User(Integer id, String name, String email, String password, String role, Instant createdate,
			Instant lastmodifydate, List<petstoreEntity> pets) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
		this.role = role;
		this.createdate = createdate;
		this.lastmodifydate = lastmodifydate;
		this.pets = pets;
	}

	public User() {
		super();
	}
}