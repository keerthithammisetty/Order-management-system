package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class product_tag_mapping {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long map_id ;
    private Long product_id;
    private Long tag_id ;
	public Long getMap_id() {
		return map_id;
	}
	public void setMap_id(Long map_id) {
		this.map_id = map_id;
	}
	public Long getProduct_id() {
		return product_id;
	}
	public void setProduct_id(Long product_id) {
		this.product_id = product_id;
	}
	public Long getTag_id() {
		return tag_id;
	}
	public void setTag_id(Long tag_id) {
		this.tag_id = tag_id;
	}
	public product_tag_mapping(Long map_id, Long product_id, Long tag_id) {
		super();
		this.map_id = map_id;
		this.product_id = product_id;
		this.tag_id = tag_id;
	}
	public product_tag_mapping() {
		super();
		// TODO Auto-generated constructor stub
	}
    

}
