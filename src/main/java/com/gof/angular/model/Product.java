package com.gof.angular.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Product {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	@Column(name = "title")
	private String title;
	

	@Column(name = "description")
	private String description;
	
//	@Column(name = "sort")
//	private String sort;
	
	@Column(name = "price")
	private int price;

	@Column(name = "discounted_Price")
	private int discountedPrice;
	
	
	@Column(name = "discount_Present")
	private int discountPresent;
	
	@Column(name = "quantity")
	private int quantity;
	

	@Column(name = "brand")
	private String brand;
	
	@Column(name = "color")
	private String color;
	
	@Embedded
	@ElementCollection
	@Column(name="sizes")
	private Set<Size>sizes = new HashSet<>();	
	
	
	@Column(name = "image_url")
	private String imageUrl;
	
	@OneToMany(mappedBy = "product",cascade = CascadeType.ALL,orphanRemoval = true)
	private List<Rating> ratings= new ArrayList<>();
	
	@OneToMany(mappedBy = "product",cascade = CascadeType.ALL,orphanRemoval = true)
	private List<Reviews> reviews=new  ArrayList<>();
	

	@Column(name = "num_Rating")
	private int numRating;
	
	@ManyToOne()
	@JoinColumn(name = "category_id")
	private Category  category;
	
	
	private LocalDateTime createdDate;


	@Override
	public String toString() {
		return "Product [id=" + id + ", title=" + title + ", description=" + description + ", price=" + price
				+ ", discountedPrice=" + discountedPrice + ", discountPresent=" + discountPresent + ", quantity="
				+ quantity + ", brand=" + brand + ", color=" + color + ", sizes=" + sizes + ", imageUrl=" + imageUrl
				+ ", ratings=" + ratings + ", reviews=" + reviews + ", numRating=" + numRating + ", category="
				+ category + ", createdDate=" + createdDate + "]";
	}
	
	
	
	
	
	
	
	
	
	
	
	

}
