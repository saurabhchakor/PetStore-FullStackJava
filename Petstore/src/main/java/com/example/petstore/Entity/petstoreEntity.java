package com.example.petstore.Entity;

import java.time.Instant;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;

@Entity
@EntityListeners(AuditingEntityListener.class)
public class petstoreEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	private String name;
	private String breed;
	private Integer age;
	private String gender;
	private Boolean status=true;
	private long price;

	@Lob
	private String imgurl;

	@CreatedDate
	private Instant createdate;

	@LastModifiedDate
	private Instant lastmodifiedate;   

	@ManyToOne
	@JoinColumn(name = "user_id")
	@JsonBackReference
	private User user;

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

	public String getBreed() {
		return breed;
	}

	public void setBreed(String breed) {
		this.breed = breed;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public long getPrice() {
		return price;
	}

	public void setPrice(long price) {
		this.price = price;
	}

	public String getImgurl() {
		return imgurl;
	}

	public void setImgurl(String imgurl) {
		this.imgurl = imgurl;
	}

	public Instant getCreatedate() {
		return createdate;
	}

	public void setCreatedate(Instant createdate) {
		this.createdate = createdate;
	}

	public Instant getLastmodifiedate() {
		return lastmodifiedate;
	}

	public void setLastmodifiedate(Instant lastmodifiedate) {
		this.lastmodifiedate = lastmodifiedate;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	@Override
	public String toString() {
		return "petstoreEntity [id=" + id + ", name=" + name + ", breed=" + breed + ", age=" + age + ", gender="
				+ gender + ", status=" + status + ", price=" + price + ", imgurl=" + imgurl + ", createdate="
				+ createdate + ", lastmodifiedate=" + lastmodifiedate + ", user=" + user + "]";
	}

	public petstoreEntity(Integer id, String name, String breed, Integer age, String gender, Boolean status, long price,
			String imgurl, Instant createdate, Instant lastmodifiedate, User user) {
		super();
		this.id = id;
		this.name = name;
		this.breed = breed;
		this.age = age;
		this.gender = gender;
		this.status = status;
		this.price = price;
		this.imgurl = imgurl;
		this.createdate = createdate;
		this.lastmodifiedate = lastmodifiedate;
		this.user = user;
	}

	public petstoreEntity() {
		super();
	}
}