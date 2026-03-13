package com.example.auth.dto;

import lombok.Data;

@Data
public class PaymentVerifyRequest {
    private Long orderId;
    private String razorpayOrderId;
    private String paymentId;
    private String signature;
	public final Long getOrderId() {
		return orderId;
	}
	public final void setOrderId(Long orderId) {
		this.orderId = orderId;
	}
	public final String getRazorpayOrderId() {
		return razorpayOrderId;
	}
	public final void setRazorpayOrderId(String razorpayOrderId) {
		this.razorpayOrderId = razorpayOrderId;
	}
	public final String getPaymentId() {
		return paymentId;
	}
	public final void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}
	public final String getSignature() {
		return signature;
	}
	public final void setSignature(String signature) {
		this.signature = signature;
	}
    
}
