package com.example.demo.models;

public class stock_alerts {
	private Long alert_id;
    private Long product_id;
    private Long threshold ;
    private String created_at;
	public Long getAlert_id() {
		return alert_id;
	}
	public void setAlert_id(Long alert_id) {
		this.alert_id = alert_id;
	}
	public Long getProduct_id() {
		return product_id;
	}
	public void setProduct_id(Long product_id) {
		this.product_id = product_id;
	}
	public Long getThreshold() {
		return threshold;
	}
	public void setThreshold(Long threshold) {
		this.threshold = threshold;
	}
	public String getCreated_at() {
		return created_at;
	}
	public void setCreated_at(String created_at) {
		this.created_at = created_at;
	}
	public stock_alerts(Long alert_id, Long product_id, Long threshold, String created_at) {
		super();
		this.alert_id = alert_id;
		this.product_id = product_id;
		this.threshold = threshold;
		this.created_at = created_at;
	}
	public stock_alerts() {
		super();
		// TODO Auto-generated constructor stub
	}
    

}
