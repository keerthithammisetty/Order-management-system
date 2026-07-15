package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class product_reviews {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long review_id;
    private Long product_id;
    private Long user_id ;
    private Long rating;
	public Long getReview_id() {
		return review_id;
	}
	public void setReview_id(Long review_id) {
		this.review_id = review_id;
	}
	public Long getProduct_id() {
		return product_id;
	}
	public void setProduct_id(Long product_id) {
		this.product_id = product_id;
	}
	public Long getUser_id() {
		return user_id;
	}
	public void setUser_id(Long user_id) {
		this.user_id = user_id;
	}
	public Long getRating() {
		return rating;
	}
	public void setRating(Long rating) {
		this.rating = rating;
	}
	public product_reviews(Long review_id, Long product_id, Long user_id, Long rating) {
		super();
		this.review_id = review_id;
		this.product_id = product_id;
		this.user_id = user_id;
		this.rating = rating;
	}
	public product_reviews() {
		super();
		// TODO Auto-generated constructor stub
	}
    
	
    

}
