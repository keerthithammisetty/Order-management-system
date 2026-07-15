package com.example.demo.models;

public class supplier_products {
	private Long supplier_product_id;
    private Long supplier_id;
    private Long product_id;
	public Long getSupplier_product_id() {
		return supplier_product_id;
	}
	public void setSupplier_product_id(Long supplier_product_id) {
		this.supplier_product_id = supplier_product_id;
	}
	public Long getSupplier_id() {
		return supplier_id;
	}
	public void setSupplier_id(Long supplier_id) {
		this.supplier_id = supplier_id;
	}
	public Long getProduct_id() {
		return product_id;
	}
	public void setProduct_id(Long product_id) {
		this.product_id = product_id;
	}
	public supplier_products(Long supplier_product_id, Long supplier_id, Long product_id) {
		super();
		this.supplier_product_id = supplier_product_id;
		this.supplier_id = supplier_id;
		this.product_id = product_id;
	}
	public supplier_products() {
		super();
		// TODO Auto-generated constructor stub
	}
    

}
