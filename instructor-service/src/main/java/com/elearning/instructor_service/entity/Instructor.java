package com.elearning.instructor_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Instructor {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
public Instructor(Long id, String name, String email, String epertise) {
	super();
	this.id = id;
	this.name = name;
	this.email = email;
	this.epertise = epertise;
}
public Long getId() {
	return id;
}
public void setId(Long id) {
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
public String getEpertise() {
	return epertise;
}
public void setEpertise(String epertise) {
	this.epertise = epertise;
}
private String name;
private String email;
private String epertise;
public Instructor() {}

}
