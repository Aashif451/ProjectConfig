package com.gof.angular.model;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentDetails {
	
	private String paymentMethod;
	private String status;
	private String paymentId;
	private String razorpayPaymentLinked;
	private String razorpayPaymentLinkReferenceid;
	private String razorpayPaymentLinkStatus;
	private String razorpayPaymentid;
	
	

}
