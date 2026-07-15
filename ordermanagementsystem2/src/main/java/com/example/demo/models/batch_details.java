package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class batch_details {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long batch_id;
	private Long product_id ;
	private Long expiry_date;
	public Long getBatch_id() {
		return batch_id;
	}
	public void setBatch_id(Long batch_id) {
		this.batch_id = batch_id;
	}
	public Long getProduct_id() {
		return product_id;
	}
	public void setProduct_id(Long product_id) {
		this.product_id = product_id;
	}
	public Long getExpiry_date() {
		return expiry_date;
	}
	public void setExpiry_date(Long expiry_date) {
		this.expiry_date = expiry_date;
	}
	public batch_details(Long batch_id, Long product_id, Long expiry_date) {
		super();
		this.batch_id = batch_id;
		this.product_id = product_id;
		this.expiry_date = expiry_date;
	}
	public batch_details() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
