package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class warehouses {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long warehouse_Id;
    private String name;
    private String location;
	public Long getWarehouse_Id() {
		return warehouse_Id;
	}
	public void setWarehouse_Id(Long warehouse_Id) {
		this.warehouse_Id = warehouse_Id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public warehouses(Long warehouse_Id, String name, String location) {
		super();
		this.warehouse_Id = warehouse_Id;
		this.name = name;
		this.location = location;
	}
	public warehouses() {
		super();
		// TODO Auto-generated constructor stub
	}
    

}
