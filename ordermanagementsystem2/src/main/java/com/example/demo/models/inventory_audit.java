package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class inventory_audit {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long audit_id;
    private Long product_id;
    private Long expected_qty;
    private Long actual_qty;
	public Long getAudit_id() {
		return audit_id;
	}
	public void setAudit_id(Long audit_id) {
		this.audit_id = audit_id;
	}
	public Long getProduct_id() {
		return product_id;
	}
	public void setProduct_id(Long product_id) {
		this.product_id = product_id;
	}
	public Long getExpected_qty() {
		return expected_qty;
	}
	public void setExpected_qty(Long expected_qty) {
		this.expected_qty = expected_qty;
	}
	public Long getActual_qty() {
		return actual_qty;
	}
	public void setActual_qty(Long actual_qty) {
		this.actual_qty = actual_qty;
	}
	public inventory_audit(Long audit_id, Long product_id, Long expected_qty, Long actual_qty) {
		super();
		this.audit_id = audit_id;
		this.product_id = product_id;
		this.expected_qty = expected_qty;
		this.actual_qty = actual_qty;
	}
	public inventory_audit() {
		super();
		// TODO Auto-generated constructor stub
	}
    
	

}
