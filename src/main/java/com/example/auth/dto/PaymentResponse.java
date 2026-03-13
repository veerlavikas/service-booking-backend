package com.example.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentResponse {
    private Long dbOrderId;
    private String razorpayOrderId;
    private double amount;
    private String key;
	public PaymentResponse(Long dbOrderId, String razorpayOrderId, double amount, String key) {
		super();
		this.dbOrderId = dbOrderId;
		this.razorpayOrderId = razorpayOrderId;
		this.amount = amount;
		this.key = key;
	}
	public final Long getDbOrderId() {
		return dbOrderId;
	}
	public final void setDbOrderId(Long dbOrderId) {
		this.dbOrderId = dbOrderId;
	}
	public final String getRazorpayOrderId() {
		return razorpayOrderId;
	}
	public final void setRazorpayOrderId(String razorpayOrderId) {
		this.razorpayOrderId = razorpayOrderId;
	}
	public final double getAmount() {
		return amount;
	}
	public final void setAmount(double amount) {
		this.amount = amount;
	}
	public final String getKey() {
		return key;
	}
	public final void setKey(String key) {
		this.key = key;
	}
    
    
}
