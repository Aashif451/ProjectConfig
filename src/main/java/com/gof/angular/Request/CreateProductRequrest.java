package com.gof.angular.Request;

import java.util.HashSet;
import java.util.Set;

import com.gof.angular.model.Size;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateProductRequrest {

	private String title;

	private String description;

	private int price;

	private int discountedPrice;

	private int discountPresent;

	private int quantity;

	private String brand;

	private String color;

	private Set<Size> sizes = new HashSet<>();
	private String imageUrl; 
	private String secondLavelCategory;
	private String thirdLavelCategory;
	private String topLavelCategory;
	

	@Override
	public String toString() {
		return "CreateProductRequrest [title=" + title + ", description=" + description + ", price=" + price
				+ ", discountedPrice=" + discountedPrice + ", discountPresent=" + discountPresent + ", quantity="
				+ quantity + ", brand=" + brand + ", color=" + color + ", sizes=" + sizes + ", imageUrl=" + imageUrl
				+ ", secondLevelCategory=" + secondLavelCategory + ", thirdLevelCategory=" + thirdLavelCategory
				+ ", topLevelCategory=" + topLavelCategory + "]";
	}




	//private LocalDateTime createdDate;

	

}
