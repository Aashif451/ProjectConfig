package com.gof.angular.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.gof.angular.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

	@Query("SELECT p FROM Product p WHERE (p.category.name = :category OR :category = '')\r\n"
			+ "    AND ((:minPrice IS NULL AND :maxPrice IS NULL) OR (p.discountedPrice BETWEEN :minPrice AND :maxPrice))\r\n"
			+ "    AND (:minDiscount IS NULL OR p.discountPresent >= :minDiscount)\r\n"
			+ "ORDER BY\r\n"
			+ "    CASE WHEN :sort = 'price_low' THEN p.discountedPrice END ASC,\r\n"
			+ "    CASE WHEN :sort = 'price_high' THEN p.discountedPrice END DESC\r\n")
	public List<Product> FilterProdcuts(@Param("category") String category, @Param("minPrice") Integer minPrice,
			@Param("maxPrice") Integer maxPrice, @Param("minDiscount") Integer minDiscount, @Param("sort") String sort

	);

}
