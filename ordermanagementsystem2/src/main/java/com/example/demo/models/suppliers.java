package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class suppliers {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long supplier_id;
    private String name;
    private String contact_info;
	public Long getSupplier_id() {
		return supplier_id;
	}
	public void setSupplier_id(Long supplier_id) {
		this.supplier_id = supplier_id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getContact_info() {
		return contact_info;
	}
	public void setContact_info(String contact_info) {
		this.contact_info = contact_info;
	}
	public suppliers(Long supplier_id, String name, String contact_info) {
		super();
		this.supplier_id = supplier_id;
		this.name = name;
		this.contact_info = contact_info;
	}
	public suppliers() {
		super();
		// TODO Auto-generated constructor stub
	}
    

}
