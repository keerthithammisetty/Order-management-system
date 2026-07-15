package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class damaged_products {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long damage_id;
    private Long product_id;
    private String quantity;
    private String reason;
	public Long getDamage_id() {
		return damage_id;
	}
	public void setDamage_id(Long damage_id) {
		this.damage_id = damage_id;
	}
	public Long getProduct_id() {
		return product_id;
	}
	public void setProduct_id(Long product_id) {
		this.product_id = product_id;
	}
	public String getQuantity() {
		return quantity;
	}
	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	public damaged_products(Long damage_id, Long product_id, String quantity, String reason) {
		super();
		this.damage_id = damage_id;
		this.product_id = product_id;
		this.quantity = quantity;
		this.reason = reason;
	}
	public damaged_products() {
		super();
		// TODO Auto-generated constructor stub
	}
    

}
