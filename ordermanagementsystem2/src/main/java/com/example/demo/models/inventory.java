package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class inventory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long inventory_Id;
    private Long product_id;
    private String quantity_available;
    private String last_update;
	public Long getInventory_Id() {
		return inventory_Id;
	}
	public void setInventory_Id(Long inventory_Id) {
		this.inventory_Id = inventory_Id;
	}
	public Long getProduct_id() {
		return product_id;
	}
	public void setProduct_id(Long product_id) {
		this.product_id = product_id;
	}
	public String getQuantity_available() {
		return quantity_available;
	}
	public void setQuantity_available(String quantity_available) {
		this.quantity_available = quantity_available;
	}
	public String getLast_update() {
		return last_update;
	}
	public void setLast_update(String last_update) {
		this.last_update = last_update;
	}
	public inventory(Long inventory_Id, Long product_id, String quantity_available, String last_update) {
		super();
		this.inventory_Id = inventory_Id;
		this.product_id = product_id;
		this.quantity_available = quantity_available;
		this.last_update = last_update;
	}
	public inventory() {
		super();
		// TODO Auto-generated constructor stub
	}
    
  

}
