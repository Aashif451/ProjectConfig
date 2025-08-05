package com.gof.angular.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.gof.angular.Request.CreateProductRequrest;
import com.gof.angular.exception.ProductException;
import com.gof.angular.model.Product;

public interface ProductService {

	public Product createProduct(CreateProductRequrest Req) ;
	
	public String deleteProduct (Long productId) throws ProductException;
	
	public Product updateProduct(Long productId , Product req) throws ProductException;
	
	public Product findProductById(Long id) throws ProductException;
	
	public List<Product> findProductByCategory(String category);
	
	public List<Product> findAllProducts();
	
	public Page<Product> getAllProduct(String category,List<String>colors,List<String> sizes,Integer minPrice,Integer maxPrice,
			Integer minDiscount, String sort,String stock,Integer pageNumber,Integer pageSize);
	
	
	
}
