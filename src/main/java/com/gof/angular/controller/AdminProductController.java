package com.gof.angular.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gof.angular.Request.CreateProductRequrest;
import com.gof.angular.exception.ProductException;
import com.gof.angular.model.Product;
import com.gof.angular.response.ApiResponse;
import com.gof.angular.service.ProductService;

@RestController
@RequestMapping("/api/admin/products")
public class AdminProductController {
	
	@Autowired
	private ProductService productService;
	
	
	@PostMapping("/")
	public ResponseEntity<Product> createProduct(@RequestBody CreateProductRequrest requrest){
		System.out.println("Inside create product  "+requrest.toString());
		Product product=productService.createProduct(requrest);
		return new ResponseEntity<Product>(product,HttpStatus.CREATED);
	}
	
	@DeleteMapping("/{productid}/delete")
	public ResponseEntity<ApiResponse> DeleteProduct(@PathVariable Long productId) throws ProductException{
		productService.deleteProduct(productId);
		ApiResponse apiResponse=new ApiResponse();
		apiResponse.setStatus(true);
		apiResponse.setMessage("Product Deleted SuccessFully");
		
		return new ResponseEntity<>(apiResponse,HttpStatus.OK);
		
		
	}
	@GetMapping("/all")
	public ResponseEntity<List<Product>> findAllProduct(){
		List<Product> products=productService.findAllProducts();
		return  new ResponseEntity<List<Product>>(products,HttpStatus.OK);
	}
	
	@PutMapping("{productId}/update")
	public ResponseEntity<Product> updateProduct(@RequestBody Product req,@PathVariable Long ProductId) throws ProductException{
		Product product=productService.updateProduct(ProductId, req);
		return new ResponseEntity<Product>(product,HttpStatus.CREATED);
		
	}
	@PostMapping("/create")
	public ResponseEntity<ApiResponse> createMultipleProduct(@RequestBody CreateProductRequrest[] req){
		
		for(CreateProductRequrest productRequrest :req) {
			productService.createProduct(productRequrest);
			
		}
		ApiResponse apiResponse=new ApiResponse();
		apiResponse.setMessage("Product Created Successfully");
		apiResponse.setStatus(true);
		return new ResponseEntity<>(apiResponse,HttpStatus.CREATED);
	}
	
}

//need to  create cartController On timming 5.51
