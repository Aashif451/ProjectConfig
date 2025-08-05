package com.gof.angular.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.gof.angular.model.Reviews;
@Repository
public interface ReviewRepository  extends JpaRepository<Reviews, Long>{
	@Query("SELECT r from Reviews r where r.product.id= :productId")
	public List<Reviews> getAllProductsReviews(@Param("productId")Long productId);

}
