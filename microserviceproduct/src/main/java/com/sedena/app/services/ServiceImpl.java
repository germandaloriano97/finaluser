package com.sedena.app.services;

import java.util.List;
import java.util.NoSuchElementException;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sedena.app.daos.IMicroserviceDAO;
import com.sedena.app.entities.Product;

@Service
public class ServiceImpl implements IService {
	
	private IMicroserviceDAO dao;
	
	public ServiceImpl(IMicroserviceDAO dao){//Se utilizará el constructor ServiceImpl //@Autowired  //Inicializa
		this.dao=dao;
	}

	@Override
	public boolean insert(Product p) {
		if(p.getId()==0) {
			Product result=dao.save(p);
			return result!=null;
		}
		return false;
	}

	@Override
	public Product selectByName(String name) {
		return dao.searchByName(name).orElseThrow();
	}

	@Override
	public boolean updateById(Product p) {
		if(dao.existsById(p.getId())) {
			dao.save(p);
			return true;
		}
		
		throw new NoSuchElementException("producto "+p.getId()+" no existe");
	}

	@Override
	public List<Product> selectAll() {
		return (List<Product>)dao.findAll(); //Se convierte de un interable a una lista
	
	
	}

	@Override
	public boolean deleteById(long id) {
		if(dao.existsById(id)) {
			dao.deleteById(id);
			return true;
		}
		throw new NoSuchElementException("El producto "+ id+" no existe");
		
	}

	@Override
	public Product selectById(long id) {
		return dao.findById(id).orElseThrow();
	}

}
