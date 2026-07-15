package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class categories {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long categoriesid;
    private String categoryname;
    private  Long parentcategoryid;
	public Long getCategoriesid() {
		return categoriesid;
	}
	public void setCategoriesid(Long categoriesid) {
		this.categoriesid = categoriesid;
	}
	public String getCategoryname() {
		return categoryname;
	}
	public void setCategoryname(String categoryname) {
		this.categoryname = categoryname;
	}
	public Long getParentcategoryid() {
		return parentcategoryid;
	}
	public void setParentcategoryid(Long parentcategoryid) {
		this.parentcategoryid = parentcategoryid;
	}
	public categories(Long categoriesid, String categoryname, Long parentcategoryid) {
		super();
		this.categoriesid = categoriesid;
		this.categoryname = categoryname;
		this.parentcategoryid = parentcategoryid;
	}
	public categories() {
		super();
		// TODO Auto-generated constructor stub
	}
	

}
