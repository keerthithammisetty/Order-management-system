package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class inventory_snapshots {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long snapshot_id ;
private Long product_id;
private Long quantity;
private Long snapshot_time;
public Long getSnapshot_id() {
	return snapshot_id;
}
public void setSnapshot_id(Long snapshot_id) {
	this.snapshot_id = snapshot_id;
}
public Long getProduct_id() {
	return product_id;
}
public void setProduct_id(Long product_id) {
	this.product_id = product_id;
}
public Long getQuantity() {
	return quantity;
}
public void setQuantity(Long quantity) {
	this.quantity = quantity;
}
public Long getSnapshot_time() {
	return snapshot_time;
}
public void setSnapshot_time(Long snapshot_time) {
	this.snapshot_time = snapshot_time;
}
public inventory_snapshots(Long snapshot_id, Long product_id, Long quantity, Long snapshot_time) {
	super();
	this.snapshot_id = snapshot_id;
	this.product_id = product_id;
	this.quantity = quantity;
	this.snapshot_time = snapshot_time;
}
public inventory_snapshots() {
	super();
	// TODO Auto-generated constructor stub
}

}
