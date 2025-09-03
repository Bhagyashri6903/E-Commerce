package com.dsp.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int p_id;   
    
    private String name;
    
   
    

  public int getP_id() {
		return p_id;
	}

	public void setP_id(int p_id) {
		this.p_id = p_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	

	@Override
	public String toString() {
		return "Product [p_id=" + p_id + ", name=" + name + "]";
	}

	public Product() {
        super();
    }

    public Product(int p_id, String name) {
        super();
        this.p_id =p_id;
        
        this.name = name;
        
    }
}
