package com.gof.angular.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.hibernate.annotations.Collate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.gof.angular.Request.CreateProductRequrest;
import com.gof.angular.exception.ProductException;
import com.gof.angular.model.Category;
import com.gof.angular.model.Product;
import com.gof.angular.repository.CategoryRepository;
import com.gof.angular.repository.ProductRepository;

@Service
public class ProductServiceImplementtation implements ProductService {

	@Autowired
	private ProductRepository productRepository;
	@Autowired
	private UserService userService;
	@Autowired
	private CategoryRepository categoryRepository;

	@Override
	public Product createProduct(CreateProductRequrest req) {
		System.out.println("top level"+req.getTopLavelCategory());
		Category topLevel = categoryRepository.findByname(req.getTopLavelCategory());

		if (topLevel == null) {
			Category topLevelCategory = new Category();
			topLevelCategory.setName(req.getTopLavelCategory());
			topLevelCategory.setLevel(1);
			topLevel = categoryRepository.save(topLevelCategory);

		}

		Category secondLevel = categoryRepository.findByNameAndParentCategory(req.getSecondLavelCategory(),
				topLevel.getName());
		System.out.println("secondLevel level"+req.getSecondLavelCategory());
		if (secondLevel == null) {
			Category secondLevelCategory = new Category();
			secondLevelCategory.setName(req.getSecondLavelCategory());
			secondLevelCategory.setParentCategory(topLevel);
			secondLevelCategory.setLevel(2);
			secondLevel=categoryRepository.save(secondLevelCategory);

		}

		Category thirdLevel = categoryRepository.findByNameAndParentCategory(req.getThirdLavelCategory(),
				topLevel.getName());
		System.out.println("thirdLevel level"+req.getThirdLavelCategory());
		if (thirdLevel == null) {
			Category thirdLevelCategory = new Category();
			thirdLevelCategory.setName(req.getThirdLavelCategory());
			thirdLevelCategory.setParentCategory(secondLevel);
			thirdLevelCategory.setLevel(3);

			thirdLevel = categoryRepository.save(thirdLevelCategory);

		}
		Product product = new Product();
		product.setTitle(req.getTitle());
		product.setColor(req.getColor());
		product.setPrice(req.getPrice());
		product.setDescription(req.getDescription());
		product.setDiscountedPrice(req.getDiscountedPrice());
		product.setDiscountPresent(req.getDiscountPresent());
		product.setImageUrl(req.getImageUrl());
		product.setBrand(req.getBrand());
		product.setSizes(req.getSizes());
		product.setQuantity(req.getQuantity());
		product.setCategory(thirdLevel);
		product.setCreatedDate(LocalDateTime.now());

		Product savedProduct = productRepository.save(product);
		return savedProduct;

	}

	@Override
	public String deleteProduct(Long productId) throws ProductException {
		Product product = findProductById(productId);
		product.getSizes().clear();
		productRepository.delete(product);
		return "Product Deleted Successfully";

	}

	@Override
	public Product updateProduct(Long productId, Product req) throws ProductException {
		Product product = findProductById(productId);
		if (req.getQuantity() != 0) {
			product.setQuantity(req.getQuantity());
		}

		return productRepository.save(product);
	}

	@Override
	public Product findProductById(Long id) throws ProductException {
		Optional<Product> opt = productRepository.findById(id);
		if (opt.isPresent()) {
			return opt.get();
		}
		throw new ProductException("product not found with id- " + id);
	}

	@Override
	public List<Product> findProductByCategory(String category) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Page<Product> getAllProduct(String category, List<String> colors, List<String> sizes, Integer minPrice,
			Integer maxPrice, Integer minDiscount, String sort, String stock, Integer pageNumber, Integer pageSize) {
		
		System.out.println("category"+category+"colors-->"+colors+"sizes-->"+sizes+"minPrice-->"+minPrice+"maxPrice-->"+maxPrice+"minDiscount-->"+minDiscount+"sort-->"+sort+"stock-->"+stock+"pageNumber-->"+pageNumber+"pageSize-->"+pageSize);
		Pageable pageable = PageRequest.of(pageNumber, pageSize);

		List<Product> products = productRepository.FilterProdcuts(category, minPrice, maxPrice, minDiscount, sort);

		if (!colors.isEmpty()) {
			products = products.stream().filter(p -> colors.stream().anyMatch(c->c.equalsIgnoreCase(p.getColor())))
					.collect(Collectors.toList());

		}
		if(stock!=null) {
			if(stock.equals("in_stock")) {
				products=products.stream().filter(p->p.getQuantity()>0).collect(Collectors.toList());
			}
			else if(stock.equals("out_of_stock")) {
				products=products.stream().filter(p->p.getQuantity() < 1).collect(Collectors.toList());
				
			}
		}
		
		int startIndex=(int) pageable.getOffset();
		int endIndex=Math.min(startIndex+pageable.getPageSize(),products.size());

		List<Product> pageContent=products.subList(startIndex, endIndex);
		Page<Product> filteredProducts=new PageImpl<>(pageContent,pageable,products.size());
		return filteredProducts;
	}

	@Override
	public List<Product> findAllProducts() {
	List<Product>products=	productRepository.findAll();
		return products;
	}

}
