package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class product_pricing_history {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long price_id;
    private Long product_id;
    private String old_price;
    private String new_price;
    private String changed_at;
	public Long getPrice_id() {
		return price_id;
	}
	public void setPrice_id(Long price_id) {
		this.price_id = price_id;
	}
	public Long getProduct_id() {
		return product_id;
	}
	public void setProduct_id(Long product_id) {
		this.product_id = product_id;
	}
	public String getOld_price() {
		return old_price;
	}
	public void setOld_price(String old_price) {
		this.old_price = old_price;
	}
	public String getNew_price() {
		return new_price;
	}
	public void setNew_price(String new_price) {
		this.new_price = new_price;
	}
	public String getChanged_at() {
		return changed_at;
	}
	public void setChanged_at(String changed_at) {
		this.changed_at = changed_at;
	}
	public product_pricing_history(Long price_id, Long product_id, String old_price, String new_price,
			String changed_at) {
		super();
		this.price_id = price_id;
		this.product_id = product_id;
		this.old_price = old_price;
		this.new_price = new_price;
		this.changed_at = changed_at;
	}
	public product_pricing_history() {
		super();
		// TODO Auto-generated constructor stub
	}
    

}
