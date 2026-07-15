package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class reorder_requests {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long reorder_id;
	private Long productId;
	private Long requested_qty;
	public Long getReorder_id() {
		return reorder_id;
	}
	public void setReorder_id(Long reorder_id) {
		this.reorder_id = reorder_id;
	}
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public Long getRequested_qty() {
		return requested_qty;
	}
	public void setRequested_qty(Long requested_qty) {
		this.requested_qty = requested_qty;
	}
	public reorder_requests(Long reorder_id, Long productId, Long requested_qty) {
		super();
		this.reorder_id = reorder_id;
		this.productId = productId;
		this.requested_qty = requested_qty;
	}
	public reorder_requests() {
		super();
		// TODO Auto-generated constructor stub
	}

}
