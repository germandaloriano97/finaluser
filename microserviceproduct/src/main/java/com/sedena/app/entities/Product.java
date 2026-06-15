package com.sedena.app.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity //esta clase será una tabla
@Table(name="products") //Solo se usa para cambiar la configuracion de la propia tabla
public class Product {
	@Id  //el atributo Id será una primaryKey (PK)
	@GeneratedValue(strategy=GenerationType.IDENTITY)  //autoincrement
	private long id;
	
	@Column(length=50)
	private String name;
	
	@Column(length=100)
	private String description;
	
	@Column(length=1000)
	private Double price;
	
	@Column(length=200)
	private long quantity;
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public long getQuantity() {
		return quantity;
	}
	public void setQuantity(long quantity) {
		this.quantity = quantity;
	}	
}