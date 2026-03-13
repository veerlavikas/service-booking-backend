package com.example.auth.service;

import com.example.auth.model.Order;
import com.example.auth.repository.OrderRepository;
import com.razorpay.RazorpayClient;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    @Value("${razorpay.key.id}")
    private String keyId;

    @Value("${razorpay.key.secret}")
    private String keySecret;

    private final OrderRepository orderRepository;

    public PaymentService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public String createRazorpayCheckout(Long orderId, double amount) {
        try {
            RazorpayClient client = new RazorpayClient(keyId, keySecret);

            JSONObject options = new JSONObject();
            options.put("amount", (int)(amount * 100));
            options.put("currency", "INR");
            options.put("description", "Service Booking Payment");
            options.put("reference_id", "order_" + orderId);

            JSONObject customer = new JSONObject();
            customer.put("name", "Service User");
            customer.put("email", "test@example.com");
            options.put("customer", customer);

            com.razorpay.PaymentLink link = client.paymentLink.create(options);

            return link.get("short_url");   // like https://rzp.io/i/xxxx

        } catch (Exception e) {
            throw new RuntimeException("Razorpay error: " + e.getMessage());
        }
    }
    public void confirmPayment(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus("PAID");
        orderRepository.save(order);
    }
}