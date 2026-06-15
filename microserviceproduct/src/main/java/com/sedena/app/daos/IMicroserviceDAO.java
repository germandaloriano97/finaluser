package com.sedena.app.daos;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.sedena.app.entities.Product;

public interface IMicroserviceDAO extends CrudRepository<Product, Long>{
	@Query("SELECT p FROM Product p WHERE p.name=:name")
	Optional<Product> searchByName(@Param("name") String name);
	@Query("SELECT p FROM Product p WHERE p.id=:id")
	Optional<Product> findById(@Param("id") long id);
}
