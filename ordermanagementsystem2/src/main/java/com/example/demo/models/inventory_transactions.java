package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class inventory_transactions {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long transactions_Id;
    private Long product_id;
    private Long type ;
    private String quanity;
    private String timestamp;
	public Long getTransactions_Id() {
		return transactions_Id;
	}
	public void setTransactions_Id(Long transactions_Id) {
		this.transactions_Id = transactions_Id;
	}
	public Long getProduct_id() {
		return product_id;
	}
	public void setProduct_id(Long product_id) {
		this.product_id = product_id;
	}
	public Long getType() {
		return type;
	}
	public void setType(Long type) {
		this.type = type;
	}
	public String getQuanity() {
		return quanity;
	}
	public void setQuanity(String quanity) {
		this.quanity = quanity;
	}
	public String getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(String timestamp) {
		this.timestamp = timestamp;
	}
	public inventory_transactions(Long transactions_Id, Long product_id, Long type, String quanity, String timestamp) {
		super();
		this.transactions_Id = transactions_Id;
		this.product_id = product_id;
		this.type = type;
		this.quanity = quanity;
		this.timestamp = timestamp;
	}
	public inventory_transactions() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    

}
