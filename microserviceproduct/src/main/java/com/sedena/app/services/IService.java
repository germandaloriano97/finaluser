package com.sedena.app.services;

import java.util.List;

import com.sedena.app.entities.Product;

public interface IService {
	boolean insert(Product p);
	Product selectByName(String name);
	List<Product> selectAll();
	Product selectById(long id);
	boolean updateById(Product p);
	boolean deleteById(long id);

}
