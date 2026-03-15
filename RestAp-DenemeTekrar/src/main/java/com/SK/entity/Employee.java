package com.SK.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "employee")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

	@Id
	@Column(name = "user_id") 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer userId; 
	
	@Column(name = "user_name")
	String userName; 
	
	@Column(name = "user_lastname")
	String userLastName; 
	
	@Column(name = "user_age")
	Integer userAge; 
}
