package com.chanduandjava.entity;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name="Employees")
@Data
@NoArgsConstructor

public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;//auto generate
	
	private String name;
	
	private String gender;
	
	private Double salary;
	
	private String dep;
	
	private String address;
	
	private String city;

	public Employee(String name, String gender, Double salary, String dep, String address, String city) {
		 
		this.name = name;
		this.gender = gender;
		this.salary = salary;
		this.dep = dep;
		this.address = address;
		this.city = city;
	}
	
	
	

}
