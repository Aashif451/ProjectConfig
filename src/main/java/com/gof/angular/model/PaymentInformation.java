package com.gof.angular.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;

public class PaymentInformation {
	
	@Column(name = "cardholder_Name")
	private String cardholderName;
	
	
	@Column(name = "card_Number")
	private String cardNumber;
	
	@Column(name = "expiration_Date")
	private LocalDateTime expirationDate;
	
	@Column(name = "cvv")
	private String cvv;
	
	

}
