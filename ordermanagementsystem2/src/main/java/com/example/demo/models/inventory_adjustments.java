package com.example.demo.models;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class inventory_adjustments {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long adjustment_id;
    private Long product_id;
    private String reason;
    private String quantity_changed;
	public Long getAdjustment_id() {
		return adjustment_id;
	}
	public void setAdjustment_id(Long adjustment_id) {
		this.adjustment_id = adjustment_id;
	}
	public Long getProduct_id() {
		return product_id;
	}
	public void setProduct_id(Long product_id) {
		this.product_id = product_id;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	public String getQuantity_changed() {
		return quantity_changed;
	}
	public void setQuantity_changed(String quantity_changed) {
		this.quantity_changed = quantity_changed;
	}
	public inventory_adjustments(Long adjustment_id, Long product_id, String reason, String quantity_changed) {
		super();
		this.adjustment_id = adjustment_id;
		this.product_id = product_id;
		this.reason = reason;
		this.quantity_changed = quantity_changed;
	}
	public inventory_adjustments() {
		super();
		// TODO Auto-generated constructor stub
	}
    

}
