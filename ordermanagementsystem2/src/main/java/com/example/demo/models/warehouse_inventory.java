package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class warehouse_inventory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long warehouse_inventory_Id;
    private Long warehouse_id;
    private Long product_id;
    private String stock;
	public Long getWarehouse_inventory_Id() {
		return warehouse_inventory_Id;
	}
	public void setWarehouse_inventory_Id(Long warehouse_inventory_Id) {
		this.warehouse_inventory_Id = warehouse_inventory_Id;
	}
	public Long getWarehouse_id() {
		return warehouse_id;
	}
	public void setWarehouse_id(Long warehouse_id) {
		this.warehouse_id = warehouse_id;
	}
	public Long getProduct_id() {
		return product_id;
	}
	public void setProduct_id(Long product_id) {
		this.product_id = product_id;
	}
	public String getStock() {
		return stock;
	}
	public void setStock(String stock) {
		this.stock = stock;
	}
	public warehouse_inventory(Long warehouse_inventory_Id, Long warehouse_id, Long product_id, String stock) {
		super();
		this.warehouse_inventory_Id = warehouse_inventory_Id;
		this.warehouse_id = warehouse_id;
		this.product_id = product_id;
		this.stock = stock;
	}
	public warehouse_inventory() {
		super();
		// TODO Auto-generated constructor stub
	}
    

}
