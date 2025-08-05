package com.gof.angular.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.gof.angular.model.Rating;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long>{
	
	@Query("SELECT r from Rating r WHERE r.product.id= :productId")
	public List<Rating > getAllPRoductsRating(@Param("productId") Long productId);
	

}
